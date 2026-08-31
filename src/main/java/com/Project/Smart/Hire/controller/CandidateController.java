package com.Project.Smart.Hire.controller;


import com.Project.Smart.Hire.entity.Candidate;
import com.Project.Smart.Hire.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/candidate")
    public class CandidateController {

        @Autowired
        private CandidateService candidateService;

        @PostMapping
        public Candidate createCandidate(@RequestBody Candidate candidate) {
            return candidateService.saveCandidate(candidate);
        }

        @GetMapping("/{id}")
        public Candidate getCandidate(@PathVariable Integer id) {
            return candidateService.getCandidateById(id);
        }

        @GetMapping
        public List<Candidate> getAll() {
            return candidateService.getAllCandidates();

    }
}
