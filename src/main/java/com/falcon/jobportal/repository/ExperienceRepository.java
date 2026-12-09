package com.falcon.jobportal.repository;

import com.falcon.jobportal.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByUserEmailOrderByIdAsc(String email);

    Optional<Experience> findByIdAndUserEmail(Long id, String email);
}
