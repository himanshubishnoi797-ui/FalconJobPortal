package com.falcon.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.List;

public class RegisterForm {

    @NotBlank(message = "Name is required")
    @Pattern(regexp = "^[A-Za-z\\s'-]{1,50}$", message = "Name must be 1-50 letters, spaces, hyphens, or apostrophes")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email address")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(regexp = "^[A-Za-z0-9@#_]{2,16}$", message = "Password must be 2-16 characters (letters, digits, @, #, _)")
    private String password;

    @NotBlank(message = "Please select gender")
    private String gender;

    private List<String> fields;

    @NotBlank(message = "Please select city")
    private String city;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<String> getFields() {
        return fields;
    }

    public void setFields(List<String> fields) {
        this.fields = fields;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
