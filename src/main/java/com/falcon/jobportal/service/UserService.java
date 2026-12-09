package com.falcon.jobportal.service;

import com.falcon.jobportal.dto.RegisterForm;
import com.falcon.jobportal.entity.AboutUser;
import com.falcon.jobportal.entity.ProfilePic;
import com.falcon.jobportal.entity.User;
import com.falcon.jobportal.repository.AboutUserRepository;
import com.falcon.jobportal.repository.ProfilePicRepository;
import com.falcon.jobportal.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    public static final String SESSION_NAME = "session_name";
    public static final String SESSION_EMAIL = "session_email";
    public static final String SESSION_GENDER = "session_gender";
    public static final String SESSION_CITY = "session_city";
    public static final String SESSION_FIELD = "session_field";
    public static final String SESSION_TITLE = "session_title";
    public static final String SESSION_SKILLS = "session_skills";
    public static final String SESSION_PIC = "session_pic";

    private final UserRepository userRepository;
    private final AboutUserRepository aboutUserRepository;
    private final ProfilePicRepository profilePicRepository;

    public UserService(UserRepository userRepository,
                       AboutUserRepository aboutUserRepository,
                       ProfilePicRepository profilePicRepository) {
        this.userRepository = userRepository;
        this.aboutUserRepository = aboutUserRepository;
        this.profilePicRepository = profilePicRepository;
    }

    @Transactional
    public User register(RegisterForm form) {
        String normalizedEmail = form.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }

        User user = new User();
        user.setName(form.getName().trim());
        user.setEmail(normalizedEmail);
        user.setPassword(form.getPassword());
        user.setGender(form.getGender());
        user.setCity(form.getCity());
        user.setField(form.getFields() != null ? String.join(", ", form.getFields()) : "");

        AboutUser aboutUser = new AboutUser(user, "", "");
        ProfilePic profilePic = new ProfilePic(user, "defaultprofile.png");
        user.setAboutUser(aboutUser);
        user.setProfilePic(profilePic);

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public Optional<User> authenticate(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        return userRepository.findByEmailAndPassword(email.trim().toLowerCase(), password);
    }

    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        return userRepository.findByEmail(email.trim().toLowerCase());
    }

    @Transactional(readOnly = true)
    public void populateSession(HttpSession session, User user) {
        session.setAttribute(SESSION_NAME, user.getName());
        session.setAttribute(SESSION_EMAIL, user.getEmail());
        session.setAttribute(SESSION_GENDER, user.getGender());
        session.setAttribute(SESSION_CITY, user.getCity());
        session.setAttribute(SESSION_FIELD, user.getField());

        AboutUser about = aboutUserRepository.findByUserEmail(user.getEmail()).orElse(null);
        session.setAttribute(SESSION_TITLE, about != null && about.getAbout() != null ? about.getAbout() : "");
        session.setAttribute(SESSION_SKILLS, about != null && about.getSkills() != null ? about.getSkills() : "");

        String pic = profilePicRepository.findByUserEmail(user.getEmail())
                .map(ProfilePic::getPath)
                .orElse("defaultprofile.png");
        session.setAttribute(SESSION_PIC, pic);
    }
}
