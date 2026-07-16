package com.workbridge.service;

import com.workbridge.model.Job;
import com.workbridge.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Optional<Job> getJobById(String id) {
        return jobRepository.findById(id);
    }

    public List<Job> getJobsByCustomerId(String customerId) {
        return jobRepository.findByCustomerId(customerId);
    }

    public void deleteJob(String id) {
        jobRepository.deleteById(id);
    }
}
