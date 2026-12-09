package com.falcon.jobportal;

import com.falcon.jobportal.dto.RegisterForm;
import com.falcon.jobportal.entity.AboutUser;
import com.falcon.jobportal.entity.ProfilePic;
import com.falcon.jobportal.entity.User;
import com.falcon.jobportal.repository.AboutUserRepository;
import com.falcon.jobportal.repository.ProfilePicRepository;
import com.falcon.jobportal.repository.UserRepository;
import com.falcon.jobportal.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpSession;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private AboutUserRepository aboutUserRepository;
    @Mock
    private ProfilePicRepository profilePicRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, aboutUserRepository, profilePicRepository);
    }

    @Test
    void registerCreatesUserWithAboutAndDefaultProfilePic() {
        RegisterForm form = new RegisterForm();
        form.setName("Alice Sharma");
        form.setEmail("Alice@Example.com");
        form.setPassword("secret12");
        form.setGender("Female");
        form.setCity("Jaipur");
        form.setFields(List.of("Information Technology", "Finance"));

        when(userRepository.existsByEmail("alice@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User saved = userService.register(form);

        assertEquals("alice@example.com", saved.getEmail());
        assertEquals("Information Technology, Finance", saved.getField());
        assertNotNull(saved.getAboutUser());
        assertNotNull(saved.getProfilePic());
        assertEquals("defaultprofile.png", saved.getProfilePic().getPath());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerRejectsDuplicateEmail() {
        RegisterForm form = new RegisterForm();
        form.setName("Alice");
        form.setEmail("dup@example.com");
        form.setPassword("pass123");
        form.setGender("Female");
        form.setCity("Delhi");

        when(userRepository.existsByEmail("dup@example.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> userService.register(form));
        verify(userRepository, never()).save(any());
    }

    @Test
    void populateSessionSetsAllProfileAttributes() {
        User user = new User();
        user.setName("Himanshu");
        user.setEmail("himanshu@example.com");
        user.setGender("Male");
        user.setCity("Udaipur");
        user.setField("Marketing");

        when(aboutUserRepository.findByUserEmail("himanshu@example.com"))
                .thenReturn(Optional.of(new AboutUser(user, "Backend Engineer", "Java, Hibernate")));
        when(profilePicRepository.findByUserEmail("himanshu@example.com"))
                .thenReturn(Optional.of(new ProfilePic(user, "avatar.png")));

        MockHttpSession session = new MockHttpSession();
        userService.populateSession(session, user);

        assertEquals("Himanshu", session.getAttribute(UserService.SESSION_NAME));
        assertEquals("himanshu@example.com", session.getAttribute(UserService.SESSION_EMAIL));
        assertEquals("Backend Engineer", session.getAttribute(UserService.SESSION_TITLE));
        assertEquals("Java, Hibernate", session.getAttribute(UserService.SESSION_SKILLS));
        assertEquals("avatar.png", session.getAttribute(UserService.SESSION_PIC));
    }
}
