package com.falcon.jobportal.repository;

import com.falcon.jobportal.entity.AboutUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AboutUserRepository extends JpaRepository<AboutUser, Long> {
    Optional<AboutUser> findByUserEmail(String email);
}
