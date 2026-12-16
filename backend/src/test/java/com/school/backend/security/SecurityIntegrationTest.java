package com.school.backend.security;

import com.school.backend.entity.Invoice;
import com.school.backend.entity.Parent;
import com.school.backend.entity.Role;
import com.school.backend.entity.Student;
import com.school.backend.entity.StudentParent;
import com.school.backend.entity.User;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.ParentRepository;
import com.school.backend.repository.StudentParentRepository;
import com.school.backend.repository.StudentRepository;
import com.school.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private JwtService jwtService;
    @Autowired private PasswordEncoder passwordEncoder;

    @MockitoBean private UserRepository userRepository;
    @MockitoBean private ParentRepository parentRepository;
    @MockitoBean private StudentParentRepository studentParentRepository;
    @MockitoBean private StudentRepository studentRepository;
    @MockitoBean private InvoiceRepository invoiceRepository;

    private User mockUser(String username, String rawPassword, String roleName) {
        Role role = new Role();
        role.setRoleName(roleName);
        User u = new User();
        u.setUserId(1);
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(rawPassword));
        u.setRole(role);
        u.setActive(true);
        return u;
    }

    @Test
    void loginSucceedsWithValidCredentialsAndFailsWithInvalid() throws Exception {
        User admin = mockUser("test_admin", "pass123", "ADMIN");
        when(userRepository.findByUsername("test_admin")).thenReturn(Optional.of(admin));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"test_admin\",\"password\":\"pass123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.username").value("test_admin"))
                .andExpect(jsonPath("$.role").value("ADMIN"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"test_admin\",\"password\":\"wrong\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void unauthenticatedAndInvalidJwtReturn401() throws Exception {
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/students")
                        .header("Authorization", "Bearer invalid.jwt.token"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void roleBasedAuthorizationEnforcedForAdminAccountantStaff() throws Exception {
        User staff = mockUser("staff1", "p", "FEE_COLLECTION_STAFF");
        User accountant = mockUser("acc1", "p", "ACCOUNTANT");
        when(userRepository.findByUsername("staff1")).thenReturn(Optional.of(staff));
        when(userRepository.findByUsername("acc1")).thenReturn(Optional.of(accountant));

        String staffToken = jwtService.generateToken("staff1", "FEE_COLLECTION_STAFF");
        String accToken = jwtService.generateToken("acc1", "ACCOUNTANT");

        // Staff cannot delete students or access concessions -> 403
        mockMvc.perform(delete("/api/students/1")
                        .header("Authorization", "Bearer " + staffToken))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/api/concessions")
                        .header("Authorization", "Bearer " + staffToken))
                .andExpect(status().isForbidden());

        // Accountant can view concessions -> 200
        mockMvc.perform(get("/api/concessions")
                        .header("Authorization", "Bearer " + accToken))
                .andExpect(status().isOk());
    }

    @Test
    void parentCanAccessOwnStudentAndInvoiceButNotOthers() throws Exception {
        User parentUser = mockUser("parent1", "p", "PARENT");
        parentUser.setUserId(50);
        when(userRepository.findByUsername("parent1")).thenReturn(Optional.of(parentUser));

        Parent p = new Parent();
        p.setParentId(500);
        p.setUserId(50);
        when(parentRepository.findByUserId(50)).thenReturn(Optional.of(p));

        StudentParent link = new StudentParent();
        link.setParentId(500);
        link.setStudentId(1);
        when(studentParentRepository.findByParentId(500)).thenReturn(List.of(link));

        Student ownStudent = new Student();
        ownStudent.setStudentId(1);
        ownStudent.setStudentName("Anu");
        ownStudent.setAdmissionNumber("ADM001");
        when(studentRepository.findById(1)).thenReturn(Optional.of(ownStudent));

        Invoice otherInvoice = new Invoice();
        otherInvoice.setInvoiceId(99);
        otherInvoice.setStudentId(2); // belongs to another student
        otherInvoice.setFinalAmount(BigDecimal.TEN);
        when(invoiceRepository.findById(99)).thenReturn(Optional.of(otherInvoice));

        String parentToken = jwtService.generateToken("parent1", "PARENT");

        mockMvc.perform(get("/api/students/1")
                        .header("Authorization", "Bearer " + parentToken))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/students/2")
                        .header("Authorization", "Bearer " + parentToken))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/api/invoices/99")
                        .header("Authorization", "Bearer " + parentToken))
                .andExpect(status().isForbidden());
    }
}
