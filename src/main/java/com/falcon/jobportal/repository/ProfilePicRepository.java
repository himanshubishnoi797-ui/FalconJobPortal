package com.falcon.jobportal.repository;

import com.falcon.jobportal.entity.ProfilePic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfilePicRepository extends JpaRepository<ProfilePic, Long> {
    Optional<ProfilePic> findByUserEmail(String email);
}
