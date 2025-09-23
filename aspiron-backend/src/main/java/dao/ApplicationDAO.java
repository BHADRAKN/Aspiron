package dao;

import model.Application;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    private Connection connection;

    public ApplicationDAO(Connection connection) {
        this.connection = connection;
    }

    // Add new application
    public boolean addApplication(Application application) {
        String sql = "INSERT INTO Application (job_id, seeker_id) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, application.getJobId());
            stmt.setInt(2, application.getSeekerId());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) return false;

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    application.setId(generatedKeys.getInt(1));
                }
            }
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get application by ID
    public Application getApplicationById(int id) {
        String sql = "SELECT * FROM Application WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToApplication(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get applications by jobId
    public List<Application> getApplicationsByJobId(int jobId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM Application WHERE job_id=? ORDER BY applied_at DESC";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                applications.add(mapResultSetToApplication(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    // Get applications by seekerId
    public List<Application> getApplicationsBySeekerId(int seekerId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM Application WHERE seeker_id=? ORDER BY applied_at DESC";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, seekerId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                applications.add(mapResultSetToApplication(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    // Update application status
    public boolean updateApplicationStatus(int id, String status) {
        String sql = "UPDATE Application SET status=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete application
    public boolean deleteApplication(int id) {
        String sql = "DELETE FROM Application WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Map ResultSet → Application
    private Application mapResultSetToApplication(ResultSet rs) throws SQLException {
        return new Application(
                rs.getInt("id"),
                rs.getInt("job_id"),
                rs.getInt("seeker_id"),
                rs.getString("status"),
                rs.getTimestamp("applied_at")
        );
    }
}
