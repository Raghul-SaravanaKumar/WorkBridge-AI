package com.workbridge.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "jobs")
public class Job {
    @Id
    private String id;
    private String customerId; // link to user/customer
    private String customerName; // Name of the customer
    private String title;
    private String requiredSkill;
    private double budget;
    private String location;
    private String description;
    
    private String status = "OPEN"; // "OPEN" or "HIRED"
    private String hiredWorkerName;
    private String hiredWorkerEmail;

    public Job() {}

    public Job(String customerId, String title, String requiredSkill, double budget, String location, String description) {
        this.customerId = customerId;
        this.title = title;
        this.requiredSkill = requiredSkill;
        this.budget = budget;
        this.location = location;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRequiredSkill() {
        return requiredSkill;
    }

    public void setRequiredSkill(String requiredSkill) {
        this.requiredSkill = requiredSkill;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHiredWorkerName() {
        return hiredWorkerName;
    }

    public void setHiredWorkerName(String hiredWorkerName) {
        this.hiredWorkerName = hiredWorkerName;
    }

    public String getHiredWorkerEmail() {
        return hiredWorkerEmail;
    }

    public void setHiredWorkerEmail(String hiredWorkerEmail) {
        this.hiredWorkerEmail = hiredWorkerEmail;
    }
}
