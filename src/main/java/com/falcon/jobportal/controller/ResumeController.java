package com.falcon.jobportal.controller;

import com.falcon.jobportal.dto.ResumeBuilderForm;
import com.falcon.jobportal.service.ProfileService;
import com.falcon.jobportal.service.ResumePdfService;
import com.falcon.jobportal.service.StorageService;
import com.falcon.jobportal.service.UserService;
import com.itextpdf.text.DocumentException;
import jakarta.servlet.http.HttpSession;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Controller
public class ResumeController {

    private final ProfileService profileService;
    private final StorageService storageService;
    private final ResumePdfService resumePdfService;

    public ResumeController(ProfileService profileService,
                            StorageService storageService,
                            ResumePdfService resumePdfService) {
        this.profileService = profileService;
        this.storageService = storageService;
        this.resumePdfService = resumePdfService;
    }

    @GetMapping({"/resume/upload", "/upload-resume.jsp"})
    public String uploadResumePage(HttpSession session, Model model) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("profilePic", profileService.getProfilePic(email));
        return "upload-resume";
    }

    @PostMapping({"/resume/upload", "/uploadres"})
    public String handleResumeUpload(@RequestParam("res") MultipartFile file,
                                     HttpSession session,
                                     Model model) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        try {
            String storedFilename = storageService.storeResume(file);
            profileService.saveResumeFilename(email, storedFilename);
            return "redirect:/profile";
        } catch (IllegalArgumentException | IOException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("profilePic", profileService.getProfilePic(email));
            return "upload-resume";
        }
    }

    @GetMapping({"/resume/download", "/download"})
    public ResponseEntity<Resource> downloadResume(HttpSession session) throws IOException {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return ResponseEntity.status(302).header(HttpHeaders.LOCATION, "/login").build();
        }
        String filename = profileService.getResumeFilename(email).orElse(null);
        if (filename == null) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = storageService.loadResume(filename);
        if (resource == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }

    @GetMapping({"/resume/builder", "/resumebuilder.jsp"})
    public String resumeBuilderPage(HttpSession session, Model model) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("educations", profileService.getEducations(email));
        model.addAttribute("experiences", profileService.getExperiences(email));
        model.addAttribute("resumeForm", new ResumeBuilderForm());
        return "resumebuilder";
    }

    @PostMapping({"/resume/builder", "/resume-builder"})
    public String buildResume(@ModelAttribute("resumeForm") ResumeBuilderForm form,
                              HttpSession session,
                              Model model) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        String name = (String) session.getAttribute(UserService.SESSION_NAME);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        try {
            resumePdfService.generateResumePdf(name, email, form);
            return "redirect:/profile";
        } catch (IOException | DocumentException ex) {
            model.addAttribute("errorMessage", "Unable to generate PDF: " + ex.getMessage());
            model.addAttribute("educations", profileService.getEducations(email));
            model.addAttribute("experiences", profileService.getExperiences(email));
            return "resumebuilder";
        }
    }

    @GetMapping({"/resume/pdf", "/pdf"})
    public Object downloadGeneratedPdf(HttpSession session) throws IOException {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        Path pdfPath = storageService.getGeneratedPdfPath(email);
        if (!Files.exists(pdfPath) || !Files.isRegularFile(pdfPath)) {
            return "redirect:/profile?pdfError=true";
        }
        Resource resource = new UrlResource(pdfPath.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + pdfPath.getFileName() + "\"")
                .body(resource);
    }
}
