
package com.spb.controller;

import com.spb.dto.ApplicationRequest;
import com.spb.dto.ApplicationResponse;
import com.spb.dto.StatusUpdateRequest;
import com.spb.entity.ApplicationStatus;
import com.spb.entity.PortalUser;
import com.spb.exception.BadRequestException;
import com.spb.service.ApplicationService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }


    @PostMapping
    public ResponseEntity<ApplicationResponse> applyJob(
            @Valid @RequestBody ApplicationRequest request) {

        ApplicationResponse response =
                applicationService.applyJob(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }


    // Applicant can view only their own applications
    @GetMapping("/my")
    public ResponseEntity<Page<ApplicationResponse>> getMyApplications(
            @AuthenticationPrincipal PortalUser user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new BadRequestException("Invalid pagination values");
        }

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                applicationService.getMyApplications(
                        user.getEmail(), pageable
                )
        );
    }

    // GET /api/applications
    // Admin can view all applications
    @GetMapping
    public ResponseEntity<Page<ApplicationResponse>> getApplications(
            @RequestParam(required = false) ApplicationStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new BadRequestException("Invalid pagination values");
        }

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                applicationService.getApplications(status, pageable)
        );
    }

    // PUT /api/applications/{id}/status
    // Admin can update application status
    @PutMapping("/{id}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request) {

        ApplicationResponse response =
                applicationService.updateStatus(id, request.getStatus());

        return ResponseEntity.ok(response);
    }
}
