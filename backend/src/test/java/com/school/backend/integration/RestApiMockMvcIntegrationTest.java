package com.school.backend.integration;

import com.school.backend.entity.Role;
import com.school.backend.entity.User;
import com.school.backend.repository.UserRepository;
import com.school.backend.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RestApiMockMvcIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @MockitoBean
    private UserRepository userRepository;

    private String adminToken;
    private String parentToken;

    @BeforeEach
    void setUpTokens() {
        User admin = createUser(1, "admin_test", "ROLE_ADMIN", "ADMIN");
        User parent = createUser(2, "parent_test", "ROLE_PARENT", "PARENT");

        when(userRepository.findByUsername("admin_test")).thenReturn(Optional.of(admin));
        when(userRepository.findByUsername("parent_test")).thenReturn(Optional.of(parent));

        adminToken = jwtService.generateToken("admin_test", "ADMIN");
        parentToken = jwtService.generateToken("parent_test", "PARENT");
    }

    private User createUser(Integer id, String username, String roleName, String shortRole) {
        Role role = new Role();
        role.setRoleId(id);
        role.setRoleName(shortRole);

        User user = new User();
        user.setUserId(id);
        user.setUsername(username);
        user.setPassword("encoded");
        user.setFullName(username);
        user.setRoleId(id);
        user.setRole(role);
        user.setActive(true);
        return user;
    }

    @Test
    @DisplayName("Unauthenticated request to protected endpoint returns 401")
    void unauthenticatedRequest_returns401() throws Exception {
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("PARENT role accessing ADMIN/ACCOUNTANT endpoint returns 403")
    void parentAccessingAdminEndpoint_returns403() throws Exception {
        mockMvc.perform(delete("/api/students/1")
                        .header("Authorization", "Bearer " + parentToken))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("ADMIN role submitting invalid student payload returns 400 with validation JSON")
    void adminInvalidStudentPayload_returns400() throws Exception {
        mockMvc.perform(post("/api/students")
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"admissionNo\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("ADMIN role fetching non-existent student returns 404")
    void adminGetMissingStudent_returns404() throws Exception {
        mockMvc.perform(get("/api/students/999999")
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("ADMIN role listing students returns 200")
    void adminListStudents_returns200() throws Exception {
        mockMvc.perform(get("/api/students")
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk());
    }
}
