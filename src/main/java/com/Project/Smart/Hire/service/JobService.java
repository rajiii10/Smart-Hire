package com.Project.Smart.Hire.service;

import java.util.List;
import com.Project.Smart.Hire.entity.Job;

public interface JobService {

    Job createJob(Job job);

    Job updateJob(int id, Job job);

    void deleteJob(int id);

    List<Job> getAllJobs();
}