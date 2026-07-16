package com.workbridge.repository;

import com.workbridge.model.Job;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface JobRepository extends MongoRepository<Job, String> {
    List<Job> findByCustomerId(String customerId);
}
