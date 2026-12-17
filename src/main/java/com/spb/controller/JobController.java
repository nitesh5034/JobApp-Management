
package com.spb.controller;

import com.spb.dto.JobResponse;
import com.spb.service.JobService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }


    @GetMapping
    public ResponseEntity<List<JobResponse>> getActiveJobs(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String category) {

        return ResponseEntity.ok(
                jobService.getActiveJobs(location, category)
        );
    }
}
