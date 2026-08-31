package com.Project.Smart.Hire.service;


import com.Project.Smart.Hire.entity.Candidate;
import com.Project.Smart.Hire.repo.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    public class CandidateService {

        @Autowired
        private CandidateRepository candidateRepository;

        public Candidate saveCandidate(Candidate candidate) {
            return candidateRepository.save(candidate);
        }

        public Candidate getCandidateById(Integer id) {
            return candidateRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Candidate not found"));
        }

        public List<Candidate> getAllCandidates() {
            return candidateRepository.findAll();
        }

}
