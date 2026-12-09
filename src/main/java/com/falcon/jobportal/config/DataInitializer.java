package com.falcon.jobportal.config;

import com.falcon.jobportal.entity.*;
import com.falcon.jobportal.repository.CompanyRepository;
import com.falcon.jobportal.repository.JobRepository;
import com.falcon.jobportal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;

    public DataInitializer(UserRepository userRepository,
                           CompanyRepository companyRepository,
                           JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (companyRepository.count() == 0) {
            Company abc = new Company();
            abc.setName("Company ABC");
            abc.setEmail("abc@example.com");
            abc.setLogo("pimages.png");
            abc.setPhoneNo("123-456-7890");
            companyRepository.save(abc);

            Company xyz = new Company();
            xyz.setName("Company XYZ");
            xyz.setEmail("xyz@example.com");
            xyz.setLogo("pimages.png");
            xyz.setPhoneNo("987-654-3210");
            companyRepository.save(xyz);

            if (jobRepository.count() == 0) {
                Job job1 = new Job();
                job1.setJobProfile("Software Engineer");
                job1.setCompany("ABC Corp");
                job1.setExperience(3);
                job1.setDescription("Developing software applications using Java and Spring Boot");
                job1.setSalary("8 - 12 LPA");
                job1.setNoOpening(5);
                job1.setLocation("Jaipur");
                job1.setTimeVenue("10:00 AM - Tech Park Jaipur");
                job1.setCompanyEmail("abc@example.com");
                job1.setContactPersonName("Aarav Sharma");
                job1.setContactPersonProfile("HR Manager");
                job1.setContactPersonPhone("123-456-7890");
                job1.setDate1(LocalDate.of(2023, 1, 1));
                job1.setTime1(LocalTime.of(9, 0));
                job1.setCompanyEntity(abc);
                jobRepository.save(job1);

                Job job2 = new Job();
                job2.setJobProfile("Data Analyst");
                job2.setCompany("XYZ Inc");
                job2.setExperience(2);
                job2.setDescription("Analyzing and interpreting business data with SQL and Python");
                job2.setSalary("6 - 9 LPA");
                job2.setNoOpening(3);
                job2.setLocation("Delhi");
                job2.setTimeVenue("11:30 AM - Connaught Place Delhi");
                job2.setCompanyEmail("xyz@example.com");
                job2.setContactPersonName("Neha Verma");
                job2.setContactPersonProfile("Talent Lead");
                job2.setContactPersonPhone("987-654-3210");
                job2.setDate1(LocalDate.of(2023, 2, 1));
                job2.setTime1(LocalTime.of(10, 30));
                job2.setCompanyEntity(xyz);
                jobRepository.save(job2);
            }
        }

        if (userRepository.count() == 0) {
            User demoUser = new User();
            demoUser.setName("Himanshu Bishnoi");
            demoUser.setEmail("himanshubishnoi432@gmail.com");
            demoUser.setPassword("123456");
            demoUser.setGender("Male");
            demoUser.setField("Marketing");
            demoUser.setCity("Udaipur");
            demoUser.setAboutUser(new AboutUser(demoUser, "Full Stack Developer", "Java, Spring Boot, Hibernate, SQL"));
            demoUser.setProfilePic(new ProfilePic(demoUser, "defaultprofile.png"));

            Education edu = new Education();
            edu.setUser(demoUser);
            edu.setSchool("Central Academy");
            edu.setDegree("10th");
            edu.setYear("2002-2017");
            edu.setGrade("95");
            edu.setDescription("Science and Mathematics");
            demoUser.getEducations().add(edu);

            Experience exp = new Experience();
            exp.setUser(demoUser);
            exp.setCompany("Microsoft");
            exp.setLocation("Udaipur");
            exp.setYear("2021-2023");
            exp.setJobTitle("Software Developer");
            exp.setDescription("Backend services and database architecture");
            demoUser.getExperiences().add(exp);

            userRepository.save(demoUser);
        }
    }
}
