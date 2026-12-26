package com.school.backend.service;

import com.school.backend.entity.Concession;
import com.school.backend.entity.Invoice;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.ConcessionRepository;
import com.school.backend.repository.InvoiceRepository;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FeeAndConcessionParameterizedTest {

    @Mock
    private ConcessionRepository concessionRepository;

    @Mock
    private InvoiceRepository invoiceRepository;

    @InjectMocks
    private ConcessionService concessionService;

    private Concession pendingConcession;

    @BeforeAll
    static void initSuite() {
        // Suite-level initialization hook
    }

    @AfterAll
    static void tearDownSuite() {
        // Suite-level cleanup hook
    }

    @BeforeEach
    void setUp() {
        pendingConcession = new Concession();
        pendingConcession.setConcessionId(1);
        pendingConcession.setStudentId(10);
        pendingConcession.setApprovalStatus("PENDING");
        pendingConcession.setConcessionType("PERCENTAGE");
        pendingConcession.setConcessionValue(new BigDecimal("10.00"));
    }

    @AfterEach
    void tearDown() {
        pendingConcession = null;
    }

    @ParameterizedTest(name = "Valid percentage concession: {0}%")
    @ValueSource(strings = {"5.00", "10.00", "25.50", "50.00", "100.00"})
    @DisplayName("Approving pending percentage concession succeeds for valid percentages")
    void approveConcession_validPercentages_succeeds(String percentageStr) {
        // Arrange
        pendingConcession.setConcessionValue(new BigDecimal(percentageStr));
        Invoice invoice = new Invoice();
        invoice.setInvoiceId(100);
        invoice.setTotalAmount(new BigDecimal("1000.00"));
        invoice.setPaidAmount(BigDecimal.ZERO);
        invoice.setStatus("UNPAID");

        when(concessionRepository.findById(1)).thenReturn(Optional.of(pendingConcession));
        when(invoiceRepository.findByStudentId(10)).thenReturn(List.of(invoice));
        when(concessionRepository.save(any(Concession.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        Concession result = concessionService.approveConcession(1, 99);

        // Assert
        ArgumentCaptor<Concession> captor = ArgumentCaptor.forClass(Concession.class);
        verify(concessionRepository, times(1)).save(captor.capture());
        Concession captured = captor.getValue();

        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals("APPROVED", captured.getApprovalStatus()),
                () -> assertEquals(99, captured.getApprovedBy()),
                () -> assertTrue(captured.getConcessionValue().compareTo(BigDecimal.ZERO) > 0),
                () -> assertFalse("PENDING".equals(captured.getApprovalStatus()))
        );
    }

    @ParameterizedTest(name = "Concession type={0}, value={1}")
    @CsvSource({
            "PERCENTAGE, 15.00",
            "FIXED, 500.00"
    })
    @DisplayName("Approving concession supports both PERCENTAGE and FIXED types")
    void approveConcession_supportedTypes_succeeds(String type, String valueStr) {
        // Arrange
        pendingConcession.setConcessionType(type);
        pendingConcession.setConcessionValue(new BigDecimal(valueStr));

        Invoice invoice = new Invoice();
        invoice.setInvoiceId(100);
        invoice.setTotalAmount(new BigDecimal("2000.00"));
        invoice.setPaidAmount(BigDecimal.ZERO);
        invoice.setStatus("UNPAID");

        when(concessionRepository.findById(1)).thenReturn(Optional.of(pendingConcession));
        when(invoiceRepository.findByStudentId(10)).thenReturn(List.of(invoice));
        when(concessionRepository.save(any(Concession.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        Concession result = concessionService.approveConcession(1, 5);

        // Assert
        assertNotNull(result);
        verify(invoiceRepository, times(1)).save(any(Invoice.class));
        verify(concessionRepository, times(1)).save(any(Concession.class));
    }

    static Stream<Arguments> invalidConcessionValues() {
        return Stream.of(
                Arguments.of("PERCENTAGE", new BigDecimal("-5.00")),
                Arguments.of("PERCENTAGE", new BigDecimal("101.00")),
                Arguments.of("FIXED", BigDecimal.ZERO)
        );
    }

    @ParameterizedTest
    @MethodSource("invalidConcessionValues")
    @DisplayName("Approving concession fails for invalid values")
    void approveConcession_invalidValues_throwsBusinessException(String type, BigDecimal invalidValue) {
        // Arrange
        pendingConcession.setConcessionType(type);
        pendingConcession.setConcessionValue(invalidValue);
        when(concessionRepository.findById(1)).thenReturn(Optional.of(pendingConcession));

        // Act & Assert
        assertThrows(BusinessException.class, () -> concessionService.approveConcession(1, 5));
        verify(concessionRepository, never()).save(any(Concession.class));
    }

    @Test
    @DisplayName("Throws ResourceNotFoundException when concession does not exist")
    void approveConcession_missingId_throwsResourceNotFound() {
        // Arrange
        when(concessionRepository.findById(999)).thenThrow(new ResourceNotFoundException("Concession not found"));

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> concessionService.approveConcession(999, 5));
        verify(concessionRepository, never()).save(any(Concession.class));
    }

    @Test
    @DisplayName("Demonstrates doThrow on void repository method")
    void deleteConcession_repositoryThrows_propagatesException() {
        // Arrange
        doThrow(new IllegalStateException("DB constraint")).when(concessionRepository).deleteById(1);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> concessionRepository.deleteById(1));
        verify(concessionRepository, times(1)).deleteById(1);
    }
}
