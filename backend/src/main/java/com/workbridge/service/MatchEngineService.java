package com.workbridge.service;

import com.workbridge.model.Job;
import com.workbridge.model.Worker;
import com.workbridge.repository.WorkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchEngineService {

    @Autowired
    private WorkerRepository workerRepository;

    public static class MatchResult {
        private String id;
        private String name;
        private String email;
        private String skill;
        private int experience;
        private String location;
        private double expectedSalary;
        private double score;

        public MatchResult(Worker worker, double score) {
            this.id = worker.getId();
            this.name = worker.getName();
            this.email = worker.getEmail();
            this.skill = worker.getSkill();
            this.experience = worker.getExperience();
            this.location = worker.getLocation();
            this.expectedSalary = worker.getExpectedSalary();
            this.score = Math.round(score * 10.0) / 10.0; // round to 1 decimal place
        }

        // Getters and setters
        public String getId() { return id; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getSkill() { return skill; }
        public int getExperience() { return experience; }
        public String getLocation() { return location; }
        public double getExpectedSalary() { return expectedSalary; }
        public double getScore() { return score; }
    }

    public List<MatchResult> recommendWorkers(Job job) {
        List<Worker> workers = workerRepository.findAll();

        return workers.stream()
                .map(worker -> {
                    double score = calculateScore(job, worker);
                    return new MatchResult(worker, score);
                })
                .sorted(Comparator.comparingDouble(MatchResult::getScore).reversed())
                .collect(Collectors.toList());
    }

    private double calculateScore(Job job, Worker worker) {
        double skillScore = 0.0;
        double locationScore = 0.0;
        double experienceScore = 0.0;
        double budgetScore = 0.0;

        // 1. Skill Match (50% max)
        String reqSkill = job.getRequiredSkill().trim().toLowerCase();
        String wSkill = worker.getSkill().trim().toLowerCase();
        if (reqSkill.equals(wSkill)) {
            skillScore = 50.0;
        } else if (wSkill.contains(reqSkill) || reqSkill.contains(wSkill)) {
            skillScore = 25.0;
        }

        // 2. Location Match (25% max)
        String jobLoc = job.getLocation().trim().toLowerCase();
        String wLoc = worker.getLocation().trim().toLowerCase();
        if (jobLoc.equals(wLoc)) {
            locationScore = 25.0;
        }

        // 3. Experience Match (15% max)
        // Max score of 15 achieved at 5+ years of experience
        int exp = worker.getExperience();
        if (exp >= 5) {
            experienceScore = 15.0;
        } else if (exp > 0) {
            experienceScore = (exp / 5.0) * 15.0;
        }

        // 4. Budget Match (10% max)
        // If expectation is less than or equal to budget -> full 10 points
        // If expectation is up to 30% higher -> partial score
        // Otherwise -> 0
        double budget = job.getBudget();
        double salary = worker.getExpectedSalary();
        if (salary <= budget) {
            budgetScore = 10.0;
        } else {
            double margin = budget * 0.3;
            if (salary <= (budget + margin) && margin > 0) {
                budgetScore = 10.0 * (1.0 - ((salary - budget) / margin));
            }
        }

        return skillScore + locationScore + experienceScore + budgetScore;
    }
}
