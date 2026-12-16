
package com.school.backend.controller;

import com.school.backend.dto.ConcessionRequest;
import com.school.backend.dto.ConcessionResponse;
import com.school.backend.entity.Concession;
import com.school.backend.repository.ConcessionRepository;
import com.school.backend.service.ConcessionService;
import com.school.backend.exception.ResourceNotFoundException;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/concessions")
@CrossOrigin(origins = "*")
@PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
public class ConcessionController {

    private final ConcessionRepository concessionRepository;
    private final ConcessionService concessionService;

    public ConcessionController(
            ConcessionRepository concessionRepository,
            ConcessionService concessionService) {

        this.concessionRepository = concessionRepository;
        this.concessionService = concessionService;
    }

    @GetMapping
    public List<ConcessionResponse> getAllConcessions() {
        return concessionRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ConcessionResponse getConcessionById(@PathVariable Integer id) {
        Concession concession = concessionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Concession not found"));

        return convertToResponse(concession);
    }

    @PostMapping
    public org.springframework.http.ResponseEntity<ConcessionResponse> createConcession(
            @Valid @RequestBody ConcessionRequest request) {

        Concession concession = new Concession();

        concession.setStudentId(request.getStudentId());
        concession.setConcessionType(request.getConcessionType());
        concession.setConcessionValue(request.getConcessionValue());
        concession.setReason(request.getReason());
        concession.setApprovalStatus("PENDING");

        Concession savedConcession = concessionRepository.save(concession);

        Concession result = concessionRepository.findById(
                savedConcession.getConcessionId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Concession not found"));

        return org.springframework.http.ResponseEntity
                .status(org.springframework.http.HttpStatus.CREATED)
                .body(convertToResponse(result));
    }

    @PutMapping("/{id}/approve")
    public ConcessionResponse approveConcession(
            @PathVariable Integer id,
            @RequestParam Integer approvedBy) {

        Concession concession =
                concessionService.approveConcession(id, approvedBy);

        Concession result = concessionRepository.findById(
                concession.getConcessionId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Concession not found"));

        return convertToResponse(result);
    }

    @PutMapping("/{id}/reject")
    public ConcessionResponse rejectConcession(@PathVariable Integer id) {
        Concession concession = concessionService.rejectConcession(id);

        Concession result = concessionRepository.findById(
                concession.getConcessionId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Concession not found"));

        return convertToResponse(result);
    }

    private ConcessionResponse convertToResponse(Concession concession) {
        return new ConcessionResponse(
                concession.getConcessionId(),
                concession.getStudentId(),
                concession.getStudent().getStudentName(),
                concession.getApprovedBy(),
                concession.getApprover() != null
                        ? concession.getApprover().getUsername()
                        : null,
                concession.getConcessionType(),
                concession.getConcessionValue(),
                concession.getReason(),
                concession.getApprovalStatus()
        );
    }
}
