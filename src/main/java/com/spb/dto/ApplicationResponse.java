
package com.spb.dto;

import com.spb.entity.ApplicationStatus;
import java.time.LocalDateTime;

public class ApplicationResponse {

    private Long id;
    private String applicantName;
    private String applicantEmail;
    private Long jobId;
    private String jobTitle;
    private ApplicationStatus status;
    private LocalDateTime appliedAt;

    public ApplicationResponse(Long id, String applicantName,
                               String applicantEmail, Long jobId, String jobTitle,
                               ApplicationStatus status, LocalDateTime appliedAt) {

        this.id = id;
        this.applicantName = applicantName;
        this.applicantEmail = applicantEmail;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    public Long getId() {
        return id;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getApplicantEmail() {
        return applicantEmail;
    }

    public Long getJobId() {
        return jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }
}
