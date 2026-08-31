package com.Project.Smart.Hire.controller;

import com.Project.Smart.Hire.entity.Candidate;
import com.Project.Smart.Hire.entity.Interview;
import com.Project.Smart.Hire.service.InterviewService;
import com.Project.Smart.Hire.repo.CandidateRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @Autowired
    private CandidateRepository candidateRepository;

    // SCHEDULE INTERVIEW
    @PostMapping("/{applicationId}")
    @PreAuthorize("hasRole('HR')")
    public Interview scheduleInterview(
            @PathVariable int applicationId,
            @RequestBody Interview interview) {

        return interviewService
                .scheduleInterview(applicationId, interview);
    }

    // GET ALL INTERVIEWS
    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public List<Interview> getAllInterviews() {

        return interviewService.getAllInterviews();
    }

    // GET MY INTERVIEWS
    @GetMapping("/my-interviews")
    @PreAuthorize("hasRole('CANDIDATE')")
    public List<Interview> myInterviews(
            @AuthenticationPrincipal User user) {

        Candidate candidate = candidateRepository
                .findByEmail(user.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found"));

        return interviewService
                .getMyInterviews(candidate.getCandidateId());
    }

    // UPDATE INTERVIEW STATUS
    @PutMapping("/{interviewId}/status")
    @PreAuthorize("hasRole('HR')")
    public Interview updateInterviewStatus(
            @PathVariable int interviewId,
            @RequestParam String status) {

        return interviewService
                .updateInterviewStatus(interviewId, status);
    }
}