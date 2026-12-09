package com.falcon.jobportal;

import com.falcon.jobportal.dto.ResumeBuilderForm;
import com.falcon.jobportal.entity.Education;
import com.falcon.jobportal.entity.Experience;
import com.falcon.jobportal.service.ProfileService;
import com.falcon.jobportal.service.ResumePdfService;
import com.falcon.jobportal.service.StorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ResumePdfServiceTest {

    @Mock
    private ProfileService profileService;

    @TempDir
    Path tempDir;

    @Test
    void generatesValidPdfResumeFile() throws Exception {
        StorageService storageService = new StorageService(tempDir.toString());
        ResumePdfService pdfService = new ResumePdfService(profileService, storageService);

        Education edu = new Education();
        edu.setYear("2018-2022");
        edu.setSchool("NIT Jaipur");
        edu.setDegree("B.Tech");
        edu.setGrade("88");

        Experience exp = new Experience();
        exp.setYear("2022-2024");
        exp.setCompany("ABC Corp");
        exp.setLocation("Jaipur");
        exp.setJobTitle("Java Developer");

        when(profileService.getEducations("test@example.com")).thenReturn(List.of(edu));
        when(profileService.getExperiences("test@example.com")).thenReturn(List.of(exp));
        when(profileService.getProfilePic("test@example.com")).thenReturn("defaultprofile.png");

        ResumeBuilderForm form = new ResumeBuilderForm();
        form.setCareer("Build scalable Spring Boot systems");
        form.setAddress("Jaipur, India");
        form.setDob("2000-01-01");
        form.setGender("Male");
        form.setLanguage("English, Hindi");
        form.setHobbies("Reading, Chess");

        Path pdf = pdfService.generateResumePdf("Test User", "test@example.com", form);

        assertTrue(Files.exists(pdf));
        assertTrue(Files.size(pdf) > 500);
    }
}
