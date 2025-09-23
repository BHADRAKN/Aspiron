package dao;

import db.DBConnection;
import model.JobSeekerProfile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobSeekerProfileDAO {

    // Add new JobSeekerProfile
    public void addJobSeekerProfile(JobSeekerProfile profile) {
        String sql = "INSERT INTO JobSeekerProfile (user_id, age, education, skills, resume_url, portfolio_links, city, area, pincode, shift_timing, weekend_availability, work_type, job_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, profile.getUserId());
            stmt.setInt(2, profile.getAge());
            stmt.setString(3, profile.getEducation());
            stmt.setString(4, profile.getSkills());
            stmt.setString(5, profile.getResumeUrl());
            stmt.setString(6, profile.getPortfolioLinks());
            stmt.setString(7, profile.getCity());
            stmt.setString(8, profile.getArea());
            stmt.setString(9, profile.getPincode());
            stmt.setString(10, profile.getShiftTiming());
            stmt.setBoolean(11, profile.isWeekendAvailability());
            stmt.setString(12, profile.getWorkType());
            stmt.setString(13, profile.getJobType());

            stmt.executeUpdate();
            System.out.println("✅ JobSeekerProfile added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get JobSeekerProfile by ID
    public JobSeekerProfile getJobSeekerProfileById(int id) {
        String sql = "SELECT * FROM JobSeekerProfile WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extractProfile(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get all JobSeekerProfiles
    public List<JobSeekerProfile> getAllJobSeekerProfiles() {
        List<JobSeekerProfile> profiles = new ArrayList<>();
        String sql = "SELECT * FROM JobSeekerProfile";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                profiles.add(extractProfile(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return profiles;
    }

    // Update JobSeekerProfile
    public void updateJobSeekerProfile(JobSeekerProfile profile) {
        String sql = "UPDATE JobSeekerProfile SET age=?, education=?, skills=?, resume_url=?, portfolio_links=?, city=?, area=?, pincode=?, shift_timing=?, weekend_availability=?, work_type=?, job_type=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, profile.getAge());
            stmt.setString(2, profile.getEducation());
            stmt.setString(3, profile.getSkills());
            stmt.setString(4, profile.getResumeUrl());
            stmt.setString(5, profile.getPortfolioLinks());
            stmt.setString(6, profile.getCity());
            stmt.setString(7, profile.getArea());
            stmt.setString(8, profile.getPincode());
            stmt.setString(9, profile.getShiftTiming());
            stmt.setBoolean(10, profile.isWeekendAvailability());
            stmt.setString(11, profile.getWorkType());
            stmt.setString(12, profile.getJobType());
            stmt.setInt(13, profile.getId());

            stmt.executeUpdate();
            System.out.println("✅ JobSeekerProfile updated successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete JobSeekerProfile
    public void deleteJobSeekerProfile(int id) {
        String sql = "DELETE FROM JobSeekerProfile WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("✅ JobSeekerProfile deleted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Helper method to extract data from ResultSet
    private JobSeekerProfile extractProfile(ResultSet rs) throws SQLException {
        JobSeekerProfile profile = new JobSeekerProfile();
        profile.setId(rs.getInt("id"));
        profile.setUserId(rs.getInt("user_id"));
        profile.setAge(rs.getInt("age"));
        profile.setEducation(rs.getString("education"));
        profile.setSkills(rs.getString("skills"));
        profile.setResumeUrl(rs.getString("resume_url"));
        profile.setPortfolioLinks(rs.getString("portfolio_links"));
        profile.setCity(rs.getString("city"));
        profile.setArea(rs.getString("area"));
        profile.setPincode(rs.getString("pincode"));
        profile.setShiftTiming(rs.getString("shift_timing"));
        profile.setWeekendAvailability(rs.getBoolean("weekend_availability"));
        profile.setWorkType(rs.getString("work_type"));
        profile.setJobType(rs.getString("job_type"));
        return profile;
    }
}
