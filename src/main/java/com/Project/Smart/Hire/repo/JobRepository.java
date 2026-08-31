package com.Project.Smart.Hire.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Project.Smart.Hire.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {

}