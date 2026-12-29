package com.books;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StructuredLoggingAndActuatorTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void correlationIdIsPropagatedAndBookCreated() throws Exception {
        String bookJson = """
                {
                  "title": "Clean Architecture",
                  "author": "Robert C. Martin",
                  "isbn": "9780134494166",
                  "publishedYear": 2017
                }
                """;

        mockMvc.perform(post("/api/books")
                        .header("X-Correlation-Id", "corr-12345")
                        .header("X-User-Email", "alice@example.com")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bookJson))
                .andExpect(status().isCreated())
                .andExpect(header().string("X-Correlation-Id", "corr-12345"));
    }

    @Test
    void actuatorHealthAndMetricsExposeCustomHealthIndicator() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.components.bookStore.status").value("UP"));

        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.names").isArray());
    }

    @Test
    void emailMaskerMasksLocalPart() {
        assertEquals("a***@example.com", EmailMasker.mask("alice@example.com"));
        assertEquals("***@example.com", EmailMasker.mask("a@example.com"));
        assertEquals("***", EmailMasker.mask(null));
    }
}
