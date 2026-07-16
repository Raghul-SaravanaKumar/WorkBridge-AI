package com.workbridge.controller;

import com.workbridge.model.Job;
import com.workbridge.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Map;
import com.workbridge.model.User;
import com.workbridge.repository.UserRepository;

@RestController
@RequestMapping("/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        job.setCustomerId(email); // set customer email/id as owner
        
        Optional<User> userOpt = userRepository.findByEmail(email);
        userOpt.ifPresent(user -> job.setCustomerName(user.getName()));
        
        return ResponseEntity.ok(jobService.createJob(job));
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/my")
    public ResponseEntity<List<Job>> getMyJobs() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(jobService.getJobsByCustomerId(email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable String id) {
        jobService.deleteJob(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/hire")
    public ResponseEntity<Job> hireWorker(@PathVariable String id, @RequestBody Map<String, String> payload) {
        Optional<Job> jobOpt = jobService.getJobById(id);
        if (jobOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Job job = jobOpt.get();
        job.setStatus("HIRED");
        job.setHiredWorkerName(payload.get("workerName"));
        job.setHiredWorkerEmail(payload.get("workerEmail"));
        
        return ResponseEntity.ok(jobService.createJob(job)); // save returns Job
    }
}
