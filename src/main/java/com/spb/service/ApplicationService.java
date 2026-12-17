
package com.spb.service;

import com.spb.dto.ApplicationRequest;
import com.spb.dto.ApplicationResponse;

import com.spb.entity.ApplicationStatus;
import com.spb.entity.Job;
import com.spb.entity.JobApplication;
import com.spb.exception.BadRequestException;
import com.spb.exception.DuplicateApplicationException;
import com.spb.exception.ResourceNotFoundException;
import com.spb.repository.ApplicationRepository;
import com.spb.repository.JobRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            JobRepository jobRepository) {

        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }

    // Submit a new job application
    @Transactional
    public ApplicationResponse applyJob(ApplicationRequest request) {

        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found"));

        if (!job.isActive()) {
            throw new BadRequestException(
                    "Applications are allowed only for active jobs");
        }

        String email = request.getApplicantEmail().trim();

        if (applicationRepository
                .existsByApplicantEmailIgnoreCaseAndJob_Id(
                        email, job.getId())) {

            throw new DuplicateApplicationException(
                    "You have already applied for this job");
        }

        JobApplication application = new JobApplication();

        application.setApplicantName(
                request.getApplicantName().trim());

        application.setApplicantEmail(email.toLowerCase());

        application.setJob(job);

        application.setStatus(ApplicationStatus.PENDING);

        try {
            JobApplication saved =
                    applicationRepository.saveAndFlush(application);

            return convertToResponse(saved);

        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateApplicationException(
                    "You have already applied for this job");
        }
    }

    // Admin: Get all applications with pagination and optional status
    @Transactional(readOnly = true)
    public Page<ApplicationResponse> getApplications(
            ApplicationStatus status, Pageable pageable) {

        Page<JobApplication> applications;

        if (status == null) {
            applications = applicationRepository.findAll(pageable);
        } else {
            applications =
                    applicationRepository.findByStatus(status, pageable);
        }

        return applications.map(this::convertToResponse);
    }

    // Applicant: Get only logged-in applicant's applications
    @Transactional(readOnly = true)
    public Page<ApplicationResponse> getMyApplications(
            String email, Pageable pageable) {

        Page<JobApplication> applications =
                applicationRepository
                        .findByApplicantEmailIgnoreCase(email, pageable);

        return applications.map(this::convertToResponse);
    }

    // Update application status
    @Transactional
    public ApplicationResponse updateStatus(
            Long id, ApplicationStatus newStatus) {

        if (newStatus == null ||
                newStatus == ApplicationStatus.PENDING) {

            throw new BadRequestException(
                    "Only APPROVED or REJECTED status is allowed");
        }

        JobApplication application =
                applicationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Application not found"));

        if (application.getStatus() != ApplicationStatus.PENDING) {
            throw new BadRequestException(
                    "Final application status cannot be changed again");
        }

        application.setStatus(newStatus);

        JobApplication updated =
                applicationRepository.save(application);

        return convertToResponse(updated);
    }

    // Convert Entity to DTO
    private ApplicationResponse convertToResponse(
            JobApplication application) {

        return new ApplicationResponse(
                application.getId(),
                application.getApplicantName(),
                application.getApplicantEmail(),
                application.getJob().getId(),
                application.getJob().getTitle(),
                application.getStatus(),
                application.getAppliedAt()
        );
    }
}
