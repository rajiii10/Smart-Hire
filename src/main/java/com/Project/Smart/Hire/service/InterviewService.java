package com.Project.Smart.Hire.service;

import com.Project.Smart.Hire.entity.Application;
import com.Project.Smart.Hire.entity.Interview;
import com.Project.Smart.Hire.repo.ApplicationRepository;
import com.Project.Smart.Hire.repo.InterviewRepository;
import com.Project.Smart.Hire.repo.CandidateRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    // SCHEDULE INTERVIEW
    public Interview scheduleInterview(
            int applicationId,
            Interview interview) {

        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        interview.setApplication(app);

        interview.setStatus("SCHEDULED");

        return interviewRepository.save(interview);
    }

    // GET ALL INTERVIEWS
    public List<Interview> getAllInterviews() {

        return interviewRepository.findAll();
    }

    // GET MY INTERVIEWS
    public List<Interview> getMyInterviews(int candidateId) {

        return interviewRepository
                .findByApplication_Candidate_CandidateId(candidateId);
    }

    // UPDATE INTERVIEW STATUS
    public Interview updateInterviewStatus(
            int interviewId,
            String status) {

        List<String> validStatuses = List.of(
                "SCHEDULED",
                "COMPLETED",
                "CANCELLED"
        );

        if (!validStatuses.contains(status)) {
            throw new RuntimeException("Invalid Interview Status");
        }

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() ->
                        new RuntimeException("Interview not found"));

        interview.setStatus(status);

        return interviewRepository.save(interview);
    }
}