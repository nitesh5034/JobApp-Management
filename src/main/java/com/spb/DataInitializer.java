
package com.spb;

import com.spb.entity.Job;
import com.spb.repository.JobRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final JobRepository jobRepository;

    public DataInitializer(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public void run(String... args) {

        if (jobRepository.count() == 0) {

            createJob("Java Developer", "ABC Technologies",
                    "Ahmedabad", "Java");

            createJob("Spring Boot Developer", "XYZ Software",
                    "Gandhinagar", "Spring Boot");

            createJob("Frontend Developer", "Tech Solutions",
                    "Ahmedabad", "Frontend");

            createJob("Junior Java Developer", "Digital Company",
                    "Surat", "Java");

            createJob("Full Stack Developer", "WebTech",
                    "Ahmedabad", "Full Stack");
        }
    }

    private void createJob(String title, String company,
                           String location, String category) {

        Job job = new Job();

        job.setTitle(title);
        job.setCompany(company);
        job.setLocation(location);
        job.setCategory(category);
        job.setActive(true);

        jobRepository.save(job);
    }
}
