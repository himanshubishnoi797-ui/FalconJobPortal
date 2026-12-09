package com.falcon.jobportal.repository;

import com.falcon.jobportal.entity.AppliedJob;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppliedJobRepository extends JpaRepository<AppliedJob, Long> {
    @EntityGraph(attributePaths = {"job"})
    List<AppliedJob> findByUserEmailOrderByIdDesc(String email);

    boolean existsByUserEmailAndJobId(String email, Long jobId);

    void deleteByUserEmailAndJobId(String email, Long jobId);
}
