package com.falcon.jobportal.controller;

import com.falcon.jobportal.entity.Job;
import com.falcon.jobportal.service.JobService;
import com.falcon.jobportal.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.HtmlUtils;

import java.util.List;

@Controller
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping({"/", "/index", "/index.jsp"})
    public String home(Model model) {
        model.addAttribute("jobs", jobService.findAllJobs());
        return "index";
    }

    @GetMapping({"/jobs/search", "/search-job", "/search-job.jsp"})
    public String searchJobPage() {
        return "search-job";
    }

    @RequestMapping(value = {"/jobs/simple-search", "/simple-search.jsp"}, method = {RequestMethod.GET, RequestMethod.POST})
    public String simpleSearch(@RequestParam(value = "technology1", required = false, defaultValue = "") String technology,
                               @RequestParam(value = "location1", required = false, defaultValue = "") String location,
                               Model model) {
        model.addAttribute("technology", technology);
        model.addAttribute("location", location);
        model.addAttribute("jobs", jobService.searchJobs(technology, location));
        return "simple-search";
    }

    @PostMapping(value = "/JobSearch", produces = "text/html;charset=UTF-8")
    @ResponseBody
    public String liveSearchByTech(@RequestParam(value = "technology", defaultValue = "") String technology) {
        List<Job> jobs = jobService.searchJobs(technology, "");
        return renderJobCardsHtml(jobs);
    }

    @PostMapping(value = "/location-search", produces = "text/html;charset=UTF-8")
    @ResponseBody
    public String liveSearchByLocation(@RequestParam(value = "location", defaultValue = "") String location) {
        List<Job> jobs = jobService.searchJobs("", location);
        return renderJobCardsHtml(jobs);
    }

    private String renderJobCardsHtml(List<Job> jobs) {
        if (jobs.isEmpty()) {
            return "<div class='col-md-12 display_job_div'><p>No matching jobs found.</p></div>";
        }
        StringBuilder sb = new StringBuilder();
        for (Job job : jobs) {
            sb.append("<div class=\"col-md-12 display_job_div\">\n")
                    .append("<b>").append(esc(job.getJobProfile())).append("</b> ")
                    .append("<span style=\"font-size: 12px; color: #9f9d9d; float: right\"> (")
                    .append(job.getDate1() != null ? esc(job.getDate1().toString()) : "")
                    .append(" &amp; ")
                    .append(job.getTime1() != null ? esc(job.getTime1().toString()) : "")
                    .append(")</span> <br>\n")
                    .append("<span class=\"fa fa-home\"></span> <span style=\"color: #9f9d9d\"> Company : </span> ")
                    .append(esc(job.getCompany())).append("<br>\n")
                    .append("<span> <span class=\"fa fa-book\"></span> <span style=\"color: #9f9d9d\"> Experience : </span> ")
                    .append(job.getExperience() != null ? job.getExperience() : "").append(" yrs</span> <br>\n")
                    .append("<span> <span class=\"fa fa-file\"></span> <span style=\"color: #9f9d9d\"> Job Description : </span> ")
                    .append(esc(job.getDescription())).append("</span> <br>\n")
                    .append("<br><a href=\"/jobs/").append(job.getId()).append("\"> See Full Details </a>\n")
                    .append("</div>");
        }
        return sb.toString();
    }

    private String esc(String val) {
        return val == null ? "" : HtmlUtils.htmlEscape(val);
    }

    @GetMapping("/jobs/{id}")
    public String jobDetail(@PathVariable("id") Long id,
                            @RequestParam(value = "applied", required = false) String applied,
                            HttpSession session,
                            Model model) {
        return loadJobDetailView(id, applied, session, model);
    }

    @GetMapping({"/job-des.jsp", "/job-description.jsp"})
    public String legacyJobDetail(@RequestParam("jid") Long id,
                                  @RequestParam(value = "applied", required = false) String applied,
                                  HttpSession session,
                                  Model model) {
        return loadJobDetailView(id, applied, session, model);
    }

    private String loadJobDetailView(Long id, String applied, HttpSession session, Model model) {
        Job job = jobService.findJobById(id).orElse(null);
        if (job == null) {
            return "redirect:/";
        }
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        boolean alreadyApplied = jobService.hasApplied(email, id);

        model.addAttribute("job", job);
        model.addAttribute("alreadyApplied", alreadyApplied);
        model.addAttribute("appliedSuccess", "true".equals(applied));
        return "job-des";
    }

    @GetMapping({"/companies", "/companies.jsp"})
    public String companies(Model model) {
        model.addAttribute("companies", jobService.findAllCompanies());
        return "companies";
    }

    @GetMapping({"/companies/jobs", "/company-jobs.jsp"})
    public String companyJobs(@RequestParam("c_email") String companyEmail, Model model) {
        model.addAttribute("companyEmail", companyEmail);
        model.addAttribute("jobs", jobService.findJobsByCompanyEmail(companyEmail));
        return "company-jobs";
    }

    @PostMapping({"/jobs/apply", "/Apply"})
    public String applyJob(@RequestParam("jobid") Long jobId, HttpSession session) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        jobService.applyToJob(email, jobId);
        return "redirect:/jobs/" + jobId + "?applied=true";
    }

    @PostMapping({"/jobs/withdraw", "/j_delete"})
    public String withdrawApplication(@RequestParam("jobid") Long jobId, HttpSession session) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        jobService.withdrawApplication(email, jobId);
        return "redirect:/applied-jobs";
    }

    @GetMapping({"/applied-jobs", "/my-applied-jobs.jsp"})
    public String myAppliedJobs(HttpSession session, Model model) {
        String email = (String) session.getAttribute(UserService.SESSION_EMAIL);
        if (email == null || email.isBlank()) {
            return "redirect:/login";
        }
        model.addAttribute("appliedJobs", jobService.findAppliedJobs(email));
        return "my-applied-jobs";
    }
}
