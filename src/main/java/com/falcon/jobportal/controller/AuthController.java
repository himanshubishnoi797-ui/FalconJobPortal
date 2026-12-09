package com.falcon.jobportal.controller;

import com.falcon.jobportal.dto.RegisterForm;
import com.falcon.jobportal.entity.User;
import com.falcon.jobportal.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping({"/login", "/login.jsp"})
    public String loginPage(@RequestParam(value = "registered", required = false) String registered,
                            Model model) {
        if ("true".equals(registered)) {
            model.addAttribute("registeredSuccess", true);
        }
        return "login";
    }

    @PostMapping({"/login", "/log"})
    public String doLogin(@RequestParam("email1") String email,
                          @RequestParam("pass1") String password,
                          @RequestParam(value = "rememberme1", required = false) String rememberMe,
                          HttpSession session,
                          HttpServletResponse response,
                          Model model) {
        Optional<User> userOpt = userService.authenticate(email, password);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if ("remember-me".equals(rememberMe)) {
                Cookie ckEmail = new Cookie("cookie_email", user.getEmail());
                ckEmail.setMaxAge(60 * 60 * 24 * 365);
                ckEmail.setPath("/");
                ckEmail.setHttpOnly(true);
                response.addCookie(ckEmail);

                Cookie ckStatus = new Cookie("cookie_status", "true");
                ckStatus.setMaxAge(60 * 60 * 24 * 365);
                ckStatus.setPath("/");
                response.addCookie(ckStatus);
            }
            userService.populateSession(session, user);
            return "redirect:/profile";
        }

        model.addAttribute("loginError", true);
        return "login";
    }

    @GetMapping({"/register", "/register.jsp"})
    public String registerPage(Model model) {
        if (!model.containsAttribute("registerForm")) {
            model.addAttribute("registerForm", new RegisterForm());
        }
        return "register";
    }

    @PostMapping({"/register", "/Reg"})
    public String doRegister(@Valid @ModelAttribute("registerForm") RegisterForm form,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            return "register";
        }
        try {
            userService.register(form);
            return "redirect:/login?registered=true";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("registerError", ex.getMessage());
            return "register";
        }
    }

    @GetMapping({"/logout", "/Logout"})
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("cookie_email".equals(cookie.getName()) || "cookie_status".equals(cookie.getName())) {
                    cookie.setMaxAge(0);
                    cookie.setPath("/");
                    response.addCookie(cookie);
                }
            }
        }
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/login";
    }
}
