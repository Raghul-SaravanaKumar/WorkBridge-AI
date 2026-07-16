package com.workbridge.service;

import com.workbridge.model.Worker;
import com.workbridge.repository.WorkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkerService {

    @Autowired
    private WorkerRepository workerRepository;

    public Worker createWorker(Worker worker) {
        return workerRepository.save(worker);
    }

    public List<Worker> getAllWorkers() {
        return workerRepository.findAll();
    }

    public Optional<Worker> getWorkerById(String id) {
        return workerRepository.findById(id);
    }

    public Optional<Worker> getWorkerByEmail(String email) {
        return workerRepository.findByEmail(email);
    }

    public Worker updateWorker(String id, Worker details) {
        Worker worker = workerRepository.findById(id).orElseThrow(() -> new RuntimeException("Worker not found"));
        worker.setName(details.getName());
        worker.setSkill(details.getSkill());
        worker.setExperience(details.getExperience());
        worker.setLocation(details.getLocation());
        worker.setExpectedSalary(details.getExpectedSalary());
        return workerRepository.save(worker);
    }

    public void deleteWorker(String id) {
        workerRepository.deleteById(id);
    }
}
