package com.falcon.jobportal;

import com.falcon.jobportal.entity.AppliedJob;
import com.falcon.jobportal.entity.Job;
import com.falcon.jobportal.entity.User;
import com.falcon.jobportal.repository.AppliedJobRepository;
import com.falcon.jobportal.repository.CompanyRepository;
import com.falcon.jobportal.repository.JobRepository;
import com.falcon.jobportal.repository.UserRepository;
import com.falcon.jobportal.service.JobService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobRepository jobRepository;
    @Mock
    private CompanyRepository companyRepository;
    @Mock
    private AppliedJobRepository appliedJobRepository;
    @Mock
    private UserRepository userRepository;

    private JobService jobService;

    @BeforeEach
    void setUp() {
        jobService = new JobService(jobRepository, companyRepository, appliedJobRepository, userRepository);
    }

    @Test
    void searchJobsRoutesToCorrectRepositoryQuery() {
        Job job = new Job();
        job.setJobProfile("Java Developer");
        when(jobRepository.findByJobProfileContainingIgnoreCaseAndLocationContainingIgnoreCase("Java", "Delhi"))
                .thenReturn(List.of(job));

        List<Job> both = jobService.searchJobs("Java", "Delhi");
        assertEquals(1, both.size());

        jobService.searchJobs("Java", "");
        verify(jobRepository).findByJobProfileContainingIgnoreCase("Java");

        jobService.searchJobs("", "Jaipur");
        verify(jobRepository).findByLocationContainingIgnoreCase("Jaipur");

        jobService.searchJobs("", "");
        verify(jobRepository).findAllByOrderByIdAsc();
    }

    @Test
    void applyToJobSkipsWhenAlreadyApplied() {
        when(appliedJobRepository.existsByUserEmailAndJobId("user@example.com", 1L)).thenReturn(true);

        jobService.applyToJob("user@example.com", 1L);

        verify(appliedJobRepository, never()).save(any());
    }

    @Test
    void applyToJobPersistsNewApplication() {
        User user = new User();
        user.setEmail("user@example.com");
        Job job = new Job();
        job.setId(1L);

        when(appliedJobRepository.existsByUserEmailAndJobId("user@example.com", 1L)).thenReturn(false);
        when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(user));
        when(jobRepository.findById(1L)).thenReturn(Optional.of(job));

        jobService.applyToJob("user@example.com", 1L);

        verify(appliedJobRepository).save(any(AppliedJob.class));
    }
}
