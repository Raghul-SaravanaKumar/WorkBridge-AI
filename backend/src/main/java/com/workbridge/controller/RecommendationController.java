package com.workbridge.controller;

import com.workbridge.model.Job;
import com.workbridge.service.JobService;
import com.workbridge.service.MatchEngineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/recommend")
@CrossOrigin(origins = "http://localhost:5173")
public class RecommendationController {

    @Autowired
    private MatchEngineService matchEngineService;

    @Autowired
    private JobService jobService;

    @GetMapping("/{jobId}")
    public ResponseEntity<List<MatchEngineService.MatchResult>> recommendWorkers(@PathVariable String jobId) {
        Optional<Job> jobOpt = jobService.getJobById(jobId);
        if (jobOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(matchEngineService.recommendWorkers(jobOpt.get()));
    }
}
