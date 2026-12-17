
package com.spb.service;

import com.spb.dto.JobResponse;
import com.spb.entity.Job;
import com.spb.repository.JobRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<JobResponse> getActiveJobs(
            String location, String category) {

        List<Job> jobs = jobRepository.findActiveJobs(
                location, category
        );

        return jobs.stream()
                .map(job -> new JobResponse(
                        job.getId(),
                        job.getTitle(),
                        job.getCompany(),
                        job.getLocation(),
                        job.getCategory(),
                        job.isActive()
                ))
                .toList();
    }
}
