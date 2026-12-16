package com.school.backend.security;

import com.school.backend.entity.Invoice;
import com.school.backend.entity.Parent;
import com.school.backend.entity.Payment;
import com.school.backend.entity.Receipt;
import com.school.backend.entity.User;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.ParentRepository;
import com.school.backend.repository.PaymentRepository;
import com.school.backend.repository.ReceiptRepository;
import com.school.backend.repository.StudentParentRepository;
import com.school.backend.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("parentAccess")
public class ParentAccessService {

    private final UserRepository userRepository;
    private final ParentRepository parentRepository;
    private final StudentParentRepository studentParentRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private final ReceiptRepository receiptRepository;

    public ParentAccessService(
            UserRepository userRepository,
            ParentRepository parentRepository,
            StudentParentRepository studentParentRepository,
            InvoiceRepository invoiceRepository,
            PaymentRepository paymentRepository,
            ReceiptRepository receiptRepository) {
        this.userRepository = userRepository;
        this.parentRepository = parentRepository;
        this.studentParentRepository = studentParentRepository;
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.receiptRepository = receiptRepository;
    }

    public boolean canAccessStudent(Authentication authentication, Integer studentId) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        if (hasStaffOrAdminRole(authentication)) {
            return true;
        }
        if (!hasRole(authentication, "ROLE_PARENT")) {
            return false;
        }
        Optional<User> userOpt = userRepository.findByUsername(authentication.getName());
        if (userOpt.isEmpty()) {
            return false;
        }
        Optional<Parent> parentOpt = parentRepository.findByUserId(userOpt.get().getUserId());
        if (parentOpt.isEmpty()) {
            return false;
        }
        return studentParentRepository.findByParentId(parentOpt.get().getParentId()).stream()
                .anyMatch(sp -> sp.getStudentId().equals(studentId));
    }

    public boolean canAccessInvoice(Authentication authentication, Integer invoiceId) {
        if (hasStaffOrAdminRole(authentication)) {
            return true;
        }
        return invoiceRepository.findById(invoiceId)
                .map(Invoice::getStudentId)
                .map(studentId -> canAccessStudent(authentication, studentId))
                .orElse(false);
    }

    public boolean canAccessPayment(Authentication authentication, Integer paymentId) {
        if (hasStaffOrAdminRole(authentication)) {
            return true;
        }
        return paymentRepository.findById(paymentId)
                .map(Payment::getInvoiceId)
                .map(invoiceId -> canAccessInvoice(authentication, invoiceId))
                .orElse(false);
    }

    public boolean canAccessReceiptById(Authentication authentication, Integer receiptId) {
        if (hasStaffOrAdminRole(authentication)) {
            return true;
        }
        return receiptRepository.findById(receiptId)
                .map(Receipt::getPaymentId)
                .map(paymentId -> canAccessPayment(authentication, paymentId))
                .orElse(false);
    }

    public boolean canAccessReceiptByNumber(Authentication authentication, String receiptNumber) {
        if (hasStaffOrAdminRole(authentication)) {
            return true;
        }
        return receiptRepository.findByReceiptNumber(receiptNumber)
                .map(Receipt::getPaymentId)
                .map(paymentId -> canAccessPayment(authentication, paymentId))
                .orElse(false);
    }

    private boolean hasStaffOrAdminRole(Authentication auth) {
        return hasRole(auth, "ROLE_ADMIN")
                || hasRole(auth, "ROLE_ACCOUNTANT")
                || hasRole(auth, "ROLE_FEE_COLLECTION_STAFF");
    }

    private boolean hasRole(Authentication auth, String role) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(role));
    }
}
