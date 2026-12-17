package com.hcl.assignment6;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void fullCrudAndValidationAndOpenApiFlow() throws Exception {
        // 1. POST -> 201 Created
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"rollNumber\":\"CS101\",\"name\":\"Aarav Sharma\",\"email\":\"aarav@college.edu\",\"department\":\"CSE\",\"gpa\":8.9}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.rollNumber").value("CS101"));

        // 2. Duplicate POST -> 409 Conflict
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"rollNumber\":\"CS101\",\"name\":\"Dup\",\"email\":\"dup@college.edu\",\"department\":\"CSE\",\"gpa\":7.0}"))
                .andExpect(status().isConflict());

        // 3. Invalid Bean Validation -> 400 Bad Request
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"rollNumber\":\"\",\"name\":\"\",\"email\":\"bad\",\"department\":\"\",\"gpa\":12.0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"));

        // 4. GET list -> 200 OK
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Aarav Sharma"));

        // 5. PATCH -> 200 OK
        mockMvc.perform(patch("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"gpa\":9.2}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.gpa").value(9.2));

        // 6. PUT -> 200 OK
        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"rollNumber\":\"CS101\",\"name\":\"Aarav S.\",\"email\":\"aarav@college.edu\",\"department\":\"AI\",\"gpa\":9.3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department").value("AI"));

        // 7. OpenAPI /v3/api-docs -> 200 OK
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk());

        // 8. DELETE -> 204 No Content, then GET -> 404 Not Found
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isNotFound());
    }
}
