package com.Project.Smart.Hire.controller;

import com.Project.Smart.Hire.entity.Application;
import com.Project.Smart.Hire.entity.Candidate;
import com.Project.Smart.Hire.service.ApplicationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    // GET MY APPLICATIONS
    @GetMapping("/my-applications")
    @PreAuthorize("hasRole('CANDIDATE')")
    public List<Application> myApplications(
            @AuthenticationPrincipal Candidate candidate) {

        return applicationService.getMyApplications(
                candidate.getCandidateId());
    }

    // APPLY JOB
    @PostMapping("/apply/{jobId}")
    @PreAuthorize("hasRole('CANDIDATE')")
    public Application applyJob(
            @PathVariable int jobId,
            @AuthenticationPrincipal Candidate candidate) {

        return applicationService.applyJob(
                jobId,
                candidate.getCandidateId());
    }

    // UPDATE APPLICATION STATUS
    @PutMapping("/{applicationId}/status")
    @PreAuthorize("hasRole('HR')")
    public Application updateStatus(
            @PathVariable int applicationId,
            @RequestParam String status) {

        return applicationService.updateStatus(applicationId, status);
    }

    // GET APPLICATIONS BY JOB
    @GetMapping("/job/{jobId}")
    @PreAuthorize("hasRole('HR')")
    public List<Application> getJobApplications(
            @PathVariable int jobId) {

        return applicationService.getApplicationsByJob(jobId);
    }

    // GET ALL APPLICATIONS
    @GetMapping
    public List<Application> getAllApplications() {

        return applicationService.getAllApplications();
    }

    // GET APPLICATION BY ID
    @GetMapping("/{id}")
    public Application getApplicationById(
            @PathVariable int id) {

        return applicationService.getApplicationById(id);
    }
}