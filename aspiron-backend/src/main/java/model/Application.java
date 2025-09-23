package model;

import java.sql.Timestamp;

public class Application {
    private int id;
    private int jobId;
    private int seekerId;
    private String status;
    private Timestamp appliedAt;

    // No-arg constructor
    public Application() {}

    // Full constructor
    public Application(int id, int jobId, int seekerId, String status, Timestamp appliedAt) {
        this.id = id;
        this.jobId = jobId;
        this.seekerId = seekerId;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    // Convenience constructor (new application, DB assigns id, status, appliedAt)
    public Application(int jobId, int seekerId) {
        this(0, jobId, seekerId, "Applied", null);
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }

    public int getSeekerId() { return seekerId; }
    public void setSeekerId(int seekerId) { this.seekerId = seekerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getAppliedAt() { return appliedAt; }
    public void setAppliedAt(Timestamp appliedAt) { this.appliedAt = appliedAt; }
}
