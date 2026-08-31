package com.Project.Smart.Hire.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Project.Smart.Hire.entity.Job;
import com.Project.Smart.Hire.entity.User;
import com.Project.Smart.Hire.repo.JobRepository;
import com.Project.Smart.Hire.repo.UserRepository;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Job createJob(Job job) {

        // 🔥 FIX: fetch user from DB before saving
        if (job.getUser() != null) {
            int userId = job.getUser().getUserId();

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            job.setUser(user);
        }

        return jobRepository.save(job);
    }

    @Override
    public Job updateJob(int id, Job job) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        existingJob.setJobTitle(job.getJobTitle());
        existingJob.setDescription(job.getDescription());

        return jobRepository.save(existingJob);
    }

    @Override
    public void deleteJob(int id) {
        jobRepository.deleteById(id);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}