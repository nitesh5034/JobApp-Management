
package com.spb.repository;

import com.spb.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    @Query("""
        SELECT j FROM Job j
        WHERE j.isActive = true
        AND (:location IS NULL OR
             LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
        AND (:category IS NULL OR
             LOWER(j.category) = LOWER(:category))
    """)
    List<Job> findActiveJobs(
            @Param("location") String location,
            @Param("category") String category
    );
}
