package com.falcon.jobportal.service;

import com.falcon.jobportal.entity.AppliedJob;
import com.falcon.jobportal.entity.Company;
import com.falcon.jobportal.entity.Job;
import com.falcon.jobportal.entity.User;
import com.falcon.jobportal.repository.AppliedJobRepository;
import com.falcon.jobportal.repository.CompanyRepository;
import com.falcon.jobportal.repository.JobRepository;
import com.falcon.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final AppliedJobRepository appliedJobRepository;
    private final UserRepository userRepository;

    public JobService(JobRepository jobRepository,
                      CompanyRepository companyRepository,
                      AppliedJobRepository appliedJobRepository,
                      UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
        this.appliedJobRepository = appliedJobRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<Job> findAllJobs() {
        return jobRepository.findAllByOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public Optional<Job> findJobById(Long id) {
        return jobRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Job> searchJobs(String technology, String location) {
        String tech = technology == null ? "" : technology.trim();
        String loc = location == null ? "" : location.trim();

        if (!tech.isEmpty() && !loc.isEmpty()) {
            return jobRepository.findByJobProfileContainingIgnoreCaseAndLocationContainingIgnoreCase(tech, loc);
        } else if (!tech.isEmpty()) {
            return jobRepository.findByJobProfileContainingIgnoreCase(tech);
        } else if (!loc.isEmpty()) {
            return jobRepository.findByLocationContainingIgnoreCase(loc);
        }
        return jobRepository.findAllByOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public List<Job> findJobsByCompanyEmail(String companyEmail) {
        if (companyEmail == null || companyEmail.isBlank()) {
            return List.of();
        }
        return jobRepository.findByCompanyEmail(companyEmail.trim());
    }

    @Transactional(readOnly = true)
    public List<Company> findAllCompanies() {
        return companyRepository.findAllByOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public boolean hasApplied(String userEmail, Long jobId) {
        if (userEmail == null || userEmail.isBlank() || jobId == null) {
            return false;
        }
        return appliedJobRepository.existsByUserEmailAndJobId(userEmail, jobId);
    }

    @Transactional
    public void applyToJob(String userEmail, Long jobId) {
        if (appliedJobRepository.existsByUserEmailAndJobId(userEmail, jobId)) {
            return;
        }
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new IllegalArgumentException("Job not found"));

        AppliedJob appliedJob = new AppliedJob(
                user,
                job,
                LocalDate.now().format(DATE_FMT),
                LocalTime.now().format(TIME_FMT)
        );
        appliedJobRepository.save(appliedJob);
    }

    @Transactional
    public void withdrawApplication(String userEmail, Long jobId) {
        appliedJobRepository.deleteByUserEmailAndJobId(userEmail, jobId);
    }

    @Transactional(readOnly = true)
    public List<AppliedJob> findAppliedJobs(String userEmail) {
        return appliedJobRepository.findByUserEmailOrderByIdDesc(userEmail);
    }
}
