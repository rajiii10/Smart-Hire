package com.Project.Smart.Hire.repo;

import com.Project.Smart.Hire.entity.Interview;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewRepository extends JpaRepository<Interview, Integer> {

    // GET CANDIDATE INTERVIEWS
    List<Interview> findByApplication_Candidate_CandidateId(int candidateId);
}