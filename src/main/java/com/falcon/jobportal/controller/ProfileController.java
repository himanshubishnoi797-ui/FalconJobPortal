package com.falcon.jobportal.controller;

import com.falcon.jobportal.dto.EducationForm;
import com.falcon.jobportal.dto.ExperienceForm;
import com.falcon.jobportal.dto.ProfileAboutForm;
import com.falcon.jobportal.entity.Education;
import com.falcon.jobportal.entity.Experience;
import com.falcon.jobportal.service.ProfileService;
import com.falcon.jobportal.service.StorageService;
import com.falcon.jobportal.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class ProfileController {

    private final ProfileService profileService;
    private final StorageService storageService;

    public ProfileController(ProfileService profileService, StorageService storageService) {
        this.profileService = profileService;
        this.storageService = storageService;
    }

    private String sessionEmail(HttpSession session) {
        return (String) session.getAttribute(UserService.SESSION_EMAIL);
    }

    @GetMapping({"/profile", "/Profile.jsp"})
    public String profilePage(@RequestParam(value = "pdfError", required = false) String pdfError,
                              HttpSession session,
                              Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("profilePic", profileService.getProfilePic(email));
        model.addAttribute("educations", profileService.getEducations(email));
        model.addAttribute("experiences", profileService.getExperiences(email));
        model.addAttribute("resumeFilename", profileService.getResumeFilename(email).orElse(null));
        model.addAttribute("pdfError", "true".equals(pdfError));
        return "profile";
    }

    @GetMapping({"/profile/about/edit", "/edit-profile-about.jsp"})
    public String editAboutPage(HttpSession session, Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        ProfileAboutForm form = new ProfileAboutForm();
        form.setName((String) session.getAttribute(UserService.SESSION_NAME));
        form.setGender((String) session.getAttribute(UserService.SESSION_GENDER));
        form.setCity((String) session.getAttribute(UserService.SESSION_CITY));
        form.setTitle((String) session.getAttribute(UserService.SESSION_TITLE));
        form.setSkills((String) session.getAttribute(UserService.SESSION_SKILLS));
        model.addAttribute("aboutForm", form);
        return "edit-profile-about";
    }

    @PostMapping({"/profile/about/edit", "/update"})
    public String updateAbout(@Valid @ModelAttribute("aboutForm") ProfileAboutForm form,
                              BindingResult bindingResult,
                              HttpSession session,
                              Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorBanner", true);
            return "edit-profile-about";
        }
        profileService.updateAboutProfile(email, form, session);
        return "redirect:/profile";
    }

    @GetMapping({"/profile/picture/edit", "/edit-profile-pic.jsp"})
    public String editProfilePicPage(HttpSession session, Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("profilePic", profileService.getProfilePic(email));
        return "edit-profile-pic";
    }

    @PostMapping({"/profile/picture/upload", "/upload"})
    public String uploadProfilePic(@RequestParam("files") MultipartFile file,
                                   HttpSession session,
                                   Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        try {
            String storedFilename = storageService.storeProfilePic(file);
            profileService.updateProfilePic(email, storedFilename, session);
            return "redirect:/profile";
        } catch (IllegalArgumentException | IOException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("profilePic", profileService.getProfilePic(email));
            return "edit-profile-pic";
        }
    }

    @GetMapping({"/profile/education/add", "/add-education-profile.jsp"})
    public String addEducationPage(HttpSession session, Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("educationForm", new EducationForm());
        return "add-education-profile";
    }

    @PostMapping({"/profile/education/add", "/AddEdu"})
    public String addEducation(@Valid @ModelAttribute("educationForm") EducationForm form,
                               BindingResult bindingResult,
                               HttpSession session,
                               Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorBanner", true);
            return "add-education-profile";
        }
        profileService.addEducation(email, form);
        return "redirect:/profile";
    }

    @GetMapping({"/profile/education/edit", "/edit-education-detail.jsp"})
    public String editEducationPage(@RequestParam("id") Long id, HttpSession session, Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        Education edu = profileService.getEducation(id, email).orElse(null);
        if (edu == null) {
            return "redirect:/profile";
        }
        EducationForm form = new EducationForm();
        form.setId(edu.getId());
        form.setSchool(edu.getSchool());
        form.setDegree(edu.getDegree());
        form.setYear(edu.getYear());
        form.setGrade(edu.getGrade());
        form.setDescription(edu.getDescription());
        model.addAttribute("educationForm", form);
        return "edit-education-detail";
    }

    @PostMapping({"/profile/education/edit", "/edit_detail"})
    public String updateEducation(@Valid @ModelAttribute("educationForm") EducationForm form,
                                  BindingResult bindingResult,
                                  HttpSession session,
                                  Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorBanner", true);
            return "edit-education-detail";
        }
        profileService.updateEducation(email, form);
        return "redirect:/profile";
    }

    @PostMapping({"/profile/education/delete", "/del"})
    public String deleteEducation(@RequestParam("id") Long id, HttpSession session) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        profileService.deleteEducation(email, id);
        return "redirect:/profile";
    }

    @GetMapping({"/profile/experience/add", "/add-experience.jsp"})
    public String addExperiencePage(HttpSession session, Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("experienceForm", new ExperienceForm());
        return "add-experience";
    }

    @PostMapping({"/profile/experience/add", "/addexp"})
    public String addExperience(@Valid @ModelAttribute("experienceForm") ExperienceForm form,
                                BindingResult bindingResult,
                                HttpSession session,
                                Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorBanner", true);
            return "add-experience";
        }
        profileService.addExperience(email, form);
        return "redirect:/profile";
    }

    @GetMapping({"/profile/experience/edit", "/edit-experience.jsp"})
    public String editExperiencePage(@RequestParam(value = "id", required = false) Long id,
                                     @RequestParam(value = "id1", required = false) Long legacyId,
                                     HttpSession session,
                                     Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        Long targetId = id != null ? id : legacyId;
        if (targetId == null) {
            return "redirect:/profile";
        }
        Experience exp = profileService.getExperience(targetId, email).orElse(null);
        if (exp == null) {
            return "redirect:/profile";
        }
        ExperienceForm form = new ExperienceForm();
        form.setId(exp.getId());
        form.setCompany(exp.getCompany());
        form.setLocation(exp.getLocation());
        form.setYear(exp.getYear());
        form.setJobTitle(exp.getJobTitle());
        form.setDescription(exp.getDescription());
        model.addAttribute("experienceForm", form);
        return "edit-experience";
    }

    @PostMapping({"/profile/experience/edit", "/upexp"})
    public String updateExperience(@Valid @ModelAttribute("experienceForm") ExperienceForm form,
                                   BindingResult bindingResult,
                                   HttpSession session,
                                   Model model) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorBanner", true);
            return "edit-experience";
        }
        profileService.updateExperience(email, form);
        return "redirect:/profile";
    }

    @PostMapping({"/profile/experience/delete", "/delexp"})
    public String deleteExperience(@RequestParam("id") Long id, HttpSession session) {
        String email = sessionEmail(session);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        profileService.deleteExperience(email, id);
        return "redirect:/profile";
    }
}
