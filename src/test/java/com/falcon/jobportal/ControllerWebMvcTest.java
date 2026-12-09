package com.falcon.jobportal;

import com.falcon.jobportal.controller.AuthController;
import com.falcon.jobportal.controller.JobController;
import com.falcon.jobportal.controller.ProfileController;
import com.falcon.jobportal.entity.Job;
import com.falcon.jobportal.entity.User;
import com.falcon.jobportal.service.JobService;
import com.falcon.jobportal.service.ProfileService;
import com.falcon.jobportal.service.StorageService;
import com.falcon.jobportal.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {AuthController.class, JobController.class, ProfileController.class})
class ControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;
    @MockBean
    private JobService jobService;
    @MockBean
    private ProfileService profileService;
    @MockBean
    private StorageService storageService;

    @Test
    void homePageLoadsJobs() throws Exception {
        Job job = new Job();
        job.setId(1L);
        job.setJobProfile("Software Engineer");
        job.setCompany("ABC Corp");
        when(jobService.findAllJobs()).thenReturn(List.of(job));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("jobs"));
    }

    @Test
    void liveJobSearchEscapesHtmlAndRendersCards() throws Exception {
        Job job = new Job();
        job.setId(10L);
        job.setJobProfile("Java <Spring> Dev");
        job.setCompany("Falcon Corp");
        job.setExperience(3);
        job.setDescription("Build APIs");
        when(jobService.searchJobs("Java", "")).thenReturn(List.of(job));

        mockMvc.perform(post("/JobSearch").param("technology", "Java"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Java &lt;Spring&gt; Dev")))
                .andExpect(content().string(containsString("/jobs/10")));
    }

    @Test
    void profileRedirectsToLoginWhenUnauthenticated() throws Exception {
        mockMvc.perform(get("/profile"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    void loginSuccessRedirectsToProfile() throws Exception {
        User user = new User();
        user.setEmail("himanshu@example.com");
        user.setName("Himanshu");
        when(userService.authenticate("himanshu@example.com", "123456")).thenReturn(Optional.of(user));

        mockMvc.perform(post("/login")
                        .param("email1", "himanshu@example.com")
                        .param("pass1", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/profile"));
    }
}
