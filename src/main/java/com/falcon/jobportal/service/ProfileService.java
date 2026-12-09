package com.falcon.jobportal.service;

import com.falcon.jobportal.dto.EducationForm;
import com.falcon.jobportal.dto.ExperienceForm;
import com.falcon.jobportal.dto.ProfileAboutForm;
import com.falcon.jobportal.entity.*;
import com.falcon.jobportal.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileService {

    private final UserRepository userRepository;
    private final AboutUserRepository aboutUserRepository;
    private final ProfilePicRepository profilePicRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final ResumeRepository resumeRepository;

    public ProfileService(UserRepository userRepository,
                          AboutUserRepository aboutUserRepository,
                          ProfilePicRepository profilePicRepository,
                          EducationRepository educationRepository,
                          ExperienceRepository experienceRepository,
                          ResumeRepository resumeRepository) {
        this.userRepository = userRepository;
        this.aboutUserRepository = aboutUserRepository;
        this.profilePicRepository = profilePicRepository;
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.resumeRepository = resumeRepository;
    }

    private User requireUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("User not found: " + email));
    }

    @Transactional
    public void updateAboutProfile(String email, ProfileAboutForm form, HttpSession session) {
        User user = requireUser(email);
        user.setName(form.getName().trim());
        user.setGender(form.getGender().trim());
        user.setCity(form.getCity().trim());
        userRepository.save(user);

        AboutUser about = aboutUserRepository.findByUserEmail(email)
                .orElseGet(() -> new AboutUser(user, "", ""));
        about.setAbout(form.getTitle() != null ? form.getTitle().trim() : "");
        about.setSkills(form.getSkills() != null ? form.getSkills().trim() : "");
        aboutUserRepository.save(about);

        session.setAttribute(UserService.SESSION_NAME, user.getName());
        session.setAttribute(UserService.SESSION_GENDER, user.getGender());
        session.setAttribute(UserService.SESSION_CITY, user.getCity());
        session.setAttribute(UserService.SESSION_TITLE, about.getAbout());
        session.setAttribute(UserService.SESSION_SKILLS, about.getSkills());
    }

    @Transactional
    public void updateProfilePic(String email, String storedFilename, HttpSession session) {
        User user = requireUser(email);
        ProfilePic pic = profilePicRepository.findByUserEmail(email)
                .orElseGet(() -> new ProfilePic(user, "defaultprofile.png"));
        pic.setPath(storedFilename);
        profilePicRepository.save(pic);
        session.setAttribute(UserService.SESSION_PIC, storedFilename);
    }

    @Transactional(readOnly = true)
    public String getProfilePic(String email) {
        return profilePicRepository.findByUserEmail(email)
                .map(ProfilePic::getPath)
                .orElse("defaultprofile.png");
    }

    @Transactional(readOnly = true)
    public List<Education> getEducations(String email) {
        return educationRepository.findByUserEmailOrderByIdAsc(email);
    }

    @Transactional(readOnly = true)
    public Optional<Education> getEducation(Long id, String email) {
        return educationRepository.findByIdAndUserEmail(id, email);
    }

    @Transactional
    public Education addEducation(String email, EducationForm form) {
        User user = requireUser(email);
        Education edu = new Education();
        edu.setUser(user);
        applyEducationForm(edu, form);
        return educationRepository.save(edu);
    }

    @Transactional
    public Education updateEducation(String email, EducationForm form) {
        Education edu = educationRepository.findByIdAndUserEmail(form.getId(), email)
                .orElseThrow(() -> new IllegalArgumentException("Education record not found"));
        applyEducationForm(edu, form);
        return educationRepository.save(edu);
    }

    @Transactional
    public void deleteEducation(String email, Long id) {
        Education edu = educationRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new IllegalArgumentException("Education record not found"));
        educationRepository.delete(edu);
    }

    private void applyEducationForm(Education edu, EducationForm form) {
        edu.setSchool(form.getSchool());
        edu.setDegree(form.getDegree());
        edu.setYear(form.getYear());
        edu.setGrade(form.getGrade());
        edu.setDescription(form.getDescription());
    }

    @Transactional(readOnly = true)
    public List<Experience> getExperiences(String email) {
        return experienceRepository.findByUserEmailOrderByIdAsc(email);
    }

    @Transactional(readOnly = true)
    public Optional<Experience> getExperience(Long id, String email) {
        return experienceRepository.findByIdAndUserEmail(id, email);
    }

    @Transactional
    public Experience addExperience(String email, ExperienceForm form) {
        User user = requireUser(email);
        Experience exp = new Experience();
        exp.setUser(user);
        applyExperienceForm(exp, form);
        return experienceRepository.save(exp);
    }

    @Transactional
    public Experience updateExperience(String email, ExperienceForm form) {
        Experience exp = experienceRepository.findByIdAndUserEmail(form.getId(), email)
                .orElseThrow(() -> new IllegalArgumentException("Experience record not found"));
        applyExperienceForm(exp, form);
        return experienceRepository.save(exp);
    }

    @Transactional
    public void deleteExperience(String email, Long id) {
        Experience exp = experienceRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new IllegalArgumentException("Experience record not found"));
        experienceRepository.delete(exp);
    }

    private void applyExperienceForm(Experience exp, ExperienceForm form) {
        exp.setCompany(form.getCompany());
        exp.setLocation(form.getLocation());
        exp.setYear(form.getYear());
        exp.setJobTitle(form.getJobTitle());
        exp.setDescription(form.getDescription());
    }

    @Transactional(readOnly = true)
    public Optional<String> getResumeFilename(String email) {
        return resumeRepository.findByUserEmail(email).map(Resume::getRpath);
    }

    @Transactional
    public void saveResumeFilename(String email, String filename) {
        User user = requireUser(email);
        Resume resume = resumeRepository.findByUserEmail(email)
                .orElseGet(() -> new Resume(user, filename));
        resume.setRpath(filename);
        resumeRepository.save(resume);
    }
}
