package com.falcon.jobportal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "applied_jobs", uniqueConstraints = {
        @UniqueConstraint(name = "uk_applied_user_job", columnNames = {"user_id", "job_id"})
})
public class AppliedJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @Column(name = "date1", length = 20)
    private String date1;

    @Column(name = "time1", length = 15)
    private String time1;

    public AppliedJob() {
    }

    public AppliedJob(User user, Job job, String date1, String time1) {
        this.user = user;
        this.job = job;
        this.date1 = date1;
        this.time1 = time1;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public String getDate1() {
        return date1;
    }

    public void setDate1(String date1) {
        this.date1 = date1;
    }

    public String getTime1() {
        return time1;
    }

    public void setTime1(String time1) {
        this.time1 = time1;
    }
}
