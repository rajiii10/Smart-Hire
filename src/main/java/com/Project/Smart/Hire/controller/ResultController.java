package com.Project.Smart.Hire.controller;

import com.Project.Smart.Hire.entity.Result;
import com.Project.Smart.Hire.service.ResultService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
public class ResultController {

    @Autowired
    private ResultService resultService;

    // CREATE RESULT
    @PostMapping("/{interviewId}")
    public Result createResult(
            @PathVariable int interviewId,
            @RequestBody Result result) {

        return resultService.createResult(
                interviewId,
                result);
    }

    // GET ALL RESULTS
    @GetMapping
    public List<Result> getAllResults() {

        return resultService.getAllResults();
    }

    // GET RESULT BY ID
    @GetMapping("/{id}")
    public Result getResultById(
            @PathVariable int id) {

        return resultService.getResultById(id);
    }
}