package com.falcon.jobportal.repository;

import com.falcon.jobportal.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EducationRepository extends JpaRepository<Education, Long> {
    List<Education> findByUserEmailOrderByIdAsc(String email);

    Optional<Education> findByIdAndUserEmail(Long id, String email);
}
