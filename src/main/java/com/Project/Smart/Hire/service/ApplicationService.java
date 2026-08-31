package com.Project.Smart.Hire.service;

import com.Project.Smart.Hire.entity.Application;
import com.Project.Smart.Hire.entity.Candidate;
import com.Project.Smart.Hire.entity.Job;
import com.Project.Smart.Hire.repo.ApplicationRepository;
import com.Project.Smart.Hire.repo.CandidateRepository;
import com.Project.Smart.Hire.repo.JobRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private JobRepository jobRepository;

    // APPLY JOB
    public Application applyJob(int jobId, int candidateId) {

        // FETCH CANDIDATE
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        // FETCH JOB
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // PREVENT DUPLICATE APPLICATION
        if (applicationRepository.existsByCandidateAndJob(candidate, job)) {
            throw new RuntimeException("Already applied for this job");
        }

        // CREATE APPLICATION
        Application app = new Application();

        app.setCandidate(candidate);
        app.setJob(job);
        app.setStatus("APPLIED");
        app.setAppliedAt(LocalDateTime.now());

        // SAVE
        return applicationRepository.save(app);
    }

    // GET MY APPLICATIONS
    public List<Application> getMyApplications(int candidateId) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        return applicationRepository.findByCandidate(candidate);
    }

    // UPDATE STATUS
    public Application updateStatus(int applicationId, String status) {

        List<String> validStatuses = List.of(
                "APPLIED",
                "SHORTLISTED",
                "REJECTED",
                "INTERVIEW_SCHEDULED"
        );

        if (!validStatuses.contains(status)) {
            throw new RuntimeException("Invalid status");
        }

        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(status);

        return applicationRepository.save(app);
    }

    // GET APPLICATIONS BY JOB
    public List<Application> getApplicationsByJob(int jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        return applicationRepository.findByJob(job);
    }

    // GET ALL APPLICATIONS
    public List<Application> getAllApplications() {

        return applicationRepository.findAll();
    }

    // GET APPLICATION BY ID
    public Application getApplicationById(int id) {

        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
    }
}