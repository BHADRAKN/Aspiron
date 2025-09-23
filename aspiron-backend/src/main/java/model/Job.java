package model;

import java.sql.Timestamp;

public class Job {
    private int id;
    private int employerId;
    private String title;
    private String description;
    private String jobType;
    private String salary;
    private String location;
    private String shift;
    private String requirements;
    private Timestamp createdAt;

    // No-arg constructor
    public Job() {}

    // Full constructor
    public Job(int id, int employerId, String title, String description, String jobType,
               String salary, String location, String shift, String requirements, Timestamp createdAt) {
        this.id = id;
        this.employerId = employerId;
        this.title = title;
        this.description = description;
        this.jobType = jobType;
        this.salary = salary;
        this.location = location;
        this.shift = shift;
        this.requirements = requirements;
        this.createdAt = createdAt;
    }

    // Constructor without id and createdAt (for new jobs)
    public Job(int employerId, String title, String description, String jobType,
               String salary, String location, String shift, String requirements) {
        this(0, employerId, title, description, jobType, salary, location, shift, requirements, null);
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getEmployerId() { return employerId; }
    public void setEmployerId(int employerId) { this.employerId = employerId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }
    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }
    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
