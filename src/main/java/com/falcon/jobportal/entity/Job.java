package com.falcon.jobportal.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_profile", nullable = false, length = 255)
    private String jobProfile;

    @Column(name = "company", nullable = false, length = 255)
    private String company;

    @Column(name = "experience")
    private Integer experience;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "salary", length = 100)
    private String salary;

    @Column(name = "no_opening")
    private Integer noOpening;

    @Column(name = "location", length = 150)
    private String location;

    @Column(name = "time_venue", length = 255)
    private String timeVenue;

    @Column(name = "c_email", length = 255)
    private String companyEmail;

    @Column(name = "c_person_name", length = 150)
    private String contactPersonName;

    @Column(name = "c_person_profile", length = 150)
    private String contactPersonProfile;

    @Column(name = "c_person_no", length = 25)
    private String contactPersonPhone;

    @Column(name = "date1")
    private LocalDate date1;

    @Column(name = "time1")
    private LocalTime time1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company companyEntity;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AppliedJob> applications = new ArrayList<>();

    public Job() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobProfile() {
        return jobProfile;
    }

    public void setJobProfile(String jobProfile) {
        this.jobProfile = jobProfile;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public Integer getNoOpening() {
        return noOpening;
    }

    public void setNoOpening(Integer noOpening) {
        this.noOpening = noOpening;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTimeVenue() {
        return timeVenue;
    }

    public void setTimeVenue(String timeVenue) {
        this.timeVenue = timeVenue;
    }

    public String getCompanyEmail() {
        return companyEmail;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }

    public String getContactPersonName() {
        return contactPersonName;
    }

    public void setContactPersonName(String contactPersonName) {
        this.contactPersonName = contactPersonName;
    }

    public String getContactPersonProfile() {
        return contactPersonProfile;
    }

    public void setContactPersonProfile(String contactPersonProfile) {
        this.contactPersonProfile = contactPersonProfile;
    }

    public String getContactPersonPhone() {
        return contactPersonPhone;
    }

    public void setContactPersonPhone(String contactPersonPhone) {
        this.contactPersonPhone = contactPersonPhone;
    }

    public LocalDate getDate1() {
        return date1;
    }

    public void setDate1(LocalDate date1) {
        this.date1 = date1;
    }

    public LocalTime getTime1() {
        return time1;
    }

    public void setTime1(LocalTime time1) {
        this.time1 = time1;
    }

    public Company getCompanyEntity() {
        return companyEntity;
    }

    public void setCompanyEntity(Company companyEntity) {
        this.companyEntity = companyEntity;
    }

    public List<AppliedJob> getApplications() {
        return applications;
    }

    public void setApplications(List<AppliedJob> applications) {
        this.applications = applications;
    }
}
