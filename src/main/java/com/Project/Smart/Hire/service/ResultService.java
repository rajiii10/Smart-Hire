package com.Project.Smart.Hire.service;

import com.Project.Smart.Hire.entity.Interview;
import com.Project.Smart.Hire.entity.Result;
import com.Project.Smart.Hire.repo.InterviewRepository;
import com.Project.Smart.Hire.repo.ResultRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private InterviewRepository interviewRepository;

    // CREATE RESULT
    public Result createResult(int interviewId, Result result) {

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() ->
                        new RuntimeException("Interview not found"));

        if (!result.getStatus().equals("SELECTED")
                && !result.getStatus().equals("REJECTED")) {

            throw new RuntimeException(
                    "Status must be SELECTED or REJECTED");
        }

        result.setInterview(interview);

        return resultRepository.save(result);
    }

    // GET ALL RESULTS
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    // GET RESULT BY ID
    public Result getResultById(int id) {

        return resultRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Result not found"));
    }
}