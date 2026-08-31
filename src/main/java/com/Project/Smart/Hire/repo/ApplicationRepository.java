package com.Project.Smart.Hire.repo;

import com.Project.Smart.Hire.entity.Application;
import com.Project.Smart.Hire.entity.Candidate;
import com.Project.Smart.Hire.entity.Job;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository
        extends JpaRepository<Application, Integer> {

    // CHECK DUPLICATE APPLICATION
    boolean existsByCandidateAndJob(Candidate candidate, Job job);

    // GET APPLICATIONS BY CANDIDATE
    List<Application> findByCandidate(Candidate candidate);

    // GET APPLICATIONS BY JOB
    List<Application> findByJob(Job job);
}