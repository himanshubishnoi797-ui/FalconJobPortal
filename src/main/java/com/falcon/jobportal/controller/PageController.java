package com.falcon.jobportal.controller;

import com.falcon.jobportal.dto.ContactForm;
import com.falcon.jobportal.service.ContactService;
import com.falcon.jobportal.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    private final ContactService contactService;

    public PageController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping({"/about", "/about-us.jsp"})
    public String aboutUs() {
        return "about-us";
    }

    @GetMapping({"/contact", "/contact-us.jsp"})
    public String contactPage(@RequestParam(value = "sent", required = false) String sent,
                              HttpSession session,
                              Model model) {
        ContactForm form = new ContactForm();
        String sessionName = (String) session.getAttribute(UserService.SESSION_NAME);
        String sessionEmail = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (sessionName != null) {
            form.setName(sessionName);
        }
        if (sessionEmail != null) {
            form.setEmail(sessionEmail);
        }
        model.addAttribute("contactForm", form);
        model.addAttribute("contactSent", "true".equals(sent));
        return "contact-us";
    }

    @PostMapping("/contact")
    public String submitContact(@Valid @ModelAttribute("contactForm") ContactForm form,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            return "contact-us";
        }
        contactService.submitContact(form);
        return "redirect:/contact?sent=true";
    }

    @GetMapping({"/greet", "/greet.jsp"})
    public String greetPage() {
        return "greet";
    }

    @PostMapping("/greet")
    public String greetSubmit(@RequestParam("name") String name, Model model) {
        model.addAttribute("greeting", "Hello, " + name + "!");
        return "greet";
    }
}
