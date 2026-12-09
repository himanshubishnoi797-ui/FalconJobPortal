package com.falcon.jobportal.repository;

import com.falcon.jobportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findAllByOrderByIdAsc();

    List<Job> findByJobProfileContainingIgnoreCase(String technology);

    List<Job> findByLocationContainingIgnoreCase(String location);

    List<Job> findByJobProfileContainingIgnoreCaseAndLocationContainingIgnoreCase(String technology, String location);

    List<Job> findByCompanyEmail(String companyEmail);
}
