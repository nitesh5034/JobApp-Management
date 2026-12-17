
package com.spb.repository;

import com.spb.entity.JobApplication;
import com.spb.entity.ApplicationStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    boolean existsByApplicantEmailIgnoreCaseAndJob_Id(
            String applicantEmail,
            Long jobId
    );

    Page<JobApplication> findByStatus(
            ApplicationStatus status,
            Pageable pageable
    );
    Page<JobApplication> findByApplicantEmailIgnoreCase(
            String email,
            Pageable pageable
    );
}
