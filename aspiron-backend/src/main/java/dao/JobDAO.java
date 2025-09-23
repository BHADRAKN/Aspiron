package dao;

import model.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    private Connection connection;

    public JobDAO(Connection connection) {
        this.connection = connection;
    }

    // Create a new Job
    public boolean addJob(Job job) {
        String sql = "INSERT INTO Job (employer_id, title, description, job_type, salary, location, shift, requirements) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, job.getEmployerId());
            stmt.setString(2, job.getTitle());
            stmt.setString(3, job.getDescription());
            stmt.setString(4, job.getJobType());
            stmt.setString(5, job.getSalary());
            stmt.setString(6, job.getLocation());
            stmt.setString(7, job.getShift());
            stmt.setString(8, job.getRequirements());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) return false;

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    job.setId(generatedKeys.getInt(1));
                }
            }
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get Job by id
    public Job getJobById(int id) {
        String sql = "SELECT * FROM Job WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToJob(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update Job
    public boolean updateJob(Job job) {
        String sql = "UPDATE Job SET employer_id=?, title=?, description=?, job_type=?, salary=?, location=?, shift=?, requirements=? " +
                     "WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, job.getEmployerId());
            stmt.setString(2, job.getTitle());
            stmt.setString(3, job.getDescription());
            stmt.setString(4, job.getJobType());
            stmt.setString(5, job.getSalary());
            stmt.setString(6, job.getLocation());
            stmt.setString(7, job.getShift());
            stmt.setString(8, job.getRequirements());
            stmt.setInt(9, job.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete Job by id
    public boolean deleteJob(int id) {
        String sql = "DELETE FROM Job WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all Jobs
    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM Job ORDER BY created_at DESC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                jobs.add(mapResultSetToJob(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    // Helper method to map ResultSet to Job object
    private Job mapResultSetToJob(ResultSet rs) throws SQLException {
        return new Job(
                rs.getInt("id"),
                rs.getInt("employer_id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("job_type"),
                rs.getString("salary"),
                rs.getString("location"),
                rs.getString("shift"),
                rs.getString("requirements"),
                rs.getTimestamp("created_at")
        );
    }
}
