package com.spb.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

    @Entity
    @Table(
            name = "job_applications",
            uniqueConstraints = {
                    @UniqueConstraint(
                            name = "uk_job_applicant_email",
                            columnNames = {"job_id", "applicant_email"}
                    )
            }
    )
    public class JobApplication {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String applicantName;

        @Column(name = "applicant_email", nullable = false)
        private String applicantEmail;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "job_id", nullable = false)
        private Job job;

        @Enumerated(EnumType.STRING)
        private ApplicationStatus status = ApplicationStatus.PENDING;

        private LocalDateTime appliedAt;

        @PrePersist
        public void onCreate() {
            if (status == null) {
                status = ApplicationStatus.PENDING;
            }
            if (appliedAt == null) {
                appliedAt = LocalDateTime.now();
            }
        }

        public JobApplication() {
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getApplicantName() {
            return applicantName;
        }

        public void setApplicantName(String applicantName) {
            this.applicantName = applicantName;
        }

        public String getApplicantEmail() {
            return applicantEmail;
        }

        public void setApplicantEmail(String applicantEmail) {
            this.applicantEmail = applicantEmail;
        }

        public Job getJob() {
            return job;
        }

        public void setJob(Job job) {
            this.job = job;
        }

        public ApplicationStatus getStatus() {
            return status;
        }

        public void setStatus(ApplicationStatus status) {
            this.status = status;
        }

        public LocalDateTime getAppliedAt() {
            return appliedAt;
        }

        public void setAppliedAt(LocalDateTime appliedAt) {
            this.appliedAt = appliedAt;
        }
    }


