
package com.school.backend.controller;

import com.school.backend.dto.InvoiceRequest;
import com.school.backend.dto.InvoiceResponse;
import com.school.backend.dto.InvoiceItemResponse;
import com.school.backend.entity.Invoice;
import com.school.backend.entity.InvoiceItem;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.InvoiceItemRepository;
import com.school.backend.service.InvoiceService;
import com.school.backend.exception.ResourceNotFoundException;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = "*")
public class InvoiceController {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceItemRepository itemRepository;
    private final InvoiceService invoiceService;

    public InvoiceController(
            InvoiceRepository invoiceRepository,
            InvoiceItemRepository itemRepository,
            InvoiceService invoiceService) {

        this.invoiceRepository = invoiceRepository;
        this.itemRepository = itemRepository;
        this.invoiceService = invoiceService;
    }

    private InvoiceItemResponse convertItemToResponse(InvoiceItem item) {

        return new InvoiceItemResponse(
                item.getInvoiceItemId(),
                item.getFeeCategoryId(),
                item.getFeeCategory() != null
                        ? item.getFeeCategory().getCategoryName() : null,
                item.getAmount()
        );
    }

    private InvoiceResponse convertToResponse(Invoice invoice) {

        String studentName = invoice.getStudent() != null
                ? invoice.getStudent().getStudentName() : null;

        List<InvoiceItemResponse> items = invoice.getInvoiceItems()
                .stream()
                .map(this::convertItemToResponse)
                .toList();

        return new InvoiceResponse(
                invoice.getInvoiceId(),
                invoice.getInvoiceNumber(),
                invoice.getStudentId(),
                studentName,
                invoice.getAcademicYear(),
                invoice.getTerm(),
                invoice.getInvoiceDate(),
                invoice.getDueDate(),
                invoice.getTotalAmount(),
                invoice.getConcessionAmount(),
                invoice.getFinalAmount(),
                invoice.getPaidAmount(),
                invoice.getStatus(),
                items
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @GetMapping
    public List<InvoiceResponse> getAllInvoices() {

        return invoiceRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @PreAuthorize("@parentAccess.canAccessInvoice(authentication, #id)")
    @GetMapping("/{id}")
    public InvoiceResponse getInvoiceById(@PathVariable Integer id) {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invoice not found"));

        return convertToResponse(invoice);
    }

    @PreAuthorize("@parentAccess.canAccessInvoice(authentication, #id)")
    @GetMapping("/{id}/items")
    public List<InvoiceItemResponse> getInvoiceItems(
            @PathVariable Integer id) {

        if (!invoiceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Invoice not found");
        }

        return itemRepository.findByInvoiceId(id)
                .stream()
                .map(this::convertItemToResponse)
                .toList();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @PostMapping
    public InvoiceResponse createInvoice(
            @Valid @RequestBody InvoiceRequest request) {

        Invoice invoice = new Invoice();

        invoice.setStudentId(request.getStudentId());
        invoice.setAcademicYear(request.getAcademicYear());
        invoice.setTerm(request.getTerm());

        invoice.setInvoiceDate(
                request.getInvoiceDate() != null
                        ? request.getInvoiceDate()
                        : LocalDate.now()
        );

        invoice.setDueDate(request.getDueDate());
        invoice.setTotalAmount(request.getTotalAmount());

        invoice.setConcessionAmount(
                request.getConcessionAmount() != null
                        ? request.getConcessionAmount()
                        : BigDecimal.ZERO
        );

        invoice.setFinalAmount(
                request.getFinalAmount() != null
                        ? request.getFinalAmount()
                        : request.getTotalAmount().subtract(
                        invoice.getConcessionAmount())
        );

        invoice.setPaidAmount(
                request.getPaidAmount() != null
                        ? request.getPaidAmount()
                        : BigDecimal.ZERO
        );

        invoice.setStatus(
                request.getStatus() != null
                        ? request.getStatus()
                        : "UNPAID"
        );

        invoice.setCreatedBy(request.getCreatedBy());

        Invoice savedInvoice = invoiceRepository.save(invoice);

        Invoice result = invoiceRepository.findById(
                savedInvoice.getInvoiceId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Invoice not found"));

        return convertToResponse(result);
    }

    @PostMapping("/generate")
    public InvoiceResponse generateInvoice(
            @RequestParam Integer studentId,
            @RequestParam String academicYear,
            @RequestParam String term,
            @RequestParam Integer createdBy) {

        Invoice invoice = invoiceService.generateInvoice(
                studentId, academicYear, term, createdBy);

        Invoice result = invoiceRepository.findById(
                invoice.getInvoiceId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Invoice not found"));

        return convertToResponse(result);
    }
}
