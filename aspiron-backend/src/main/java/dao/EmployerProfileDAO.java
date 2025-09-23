package dao;

import model.EmployerProfile;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployerProfileDAO {

    private Connection connection;

    public EmployerProfileDAO(Connection connection) {
        this.connection = connection;
    }

    // Create a new EmployerProfile
    public boolean addEmployerProfile(EmployerProfile profile) {
        String sql = "INSERT INTO EmployerProfile (user_id, company_name, logo_url, industry, address, city, pincode, contact_email, contact_phone) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, profile.getUserId());
            stmt.setString(2, profile.getCompanyName());
            stmt.setString(3, profile.getLogoUrl());
            stmt.setString(4, profile.getIndustry());
            stmt.setString(5, profile.getAddress());
            stmt.setString(6, profile.getCity());
            stmt.setString(7, profile.getPincode());
            stmt.setString(8, profile.getContactEmail());
            stmt.setString(9, profile.getContactPhone());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                return false;
            }

            // Set generated id back to the object
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    profile.setId(generatedKeys.getInt(1));
                }
            }

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read an EmployerProfile by id
    public EmployerProfile getEmployerProfileById(int id) {
        String sql = "SELECT * FROM EmployerProfile WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToEmployerProfile(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update an existing EmployerProfile
    public boolean updateEmployerProfile(EmployerProfile profile) {
        String sql = "UPDATE EmployerProfile SET user_id=?, company_name=?, logo_url=?, industry=?, address=?, city=?, pincode=?, contact_email=?, contact_phone=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, profile.getUserId());
            stmt.setString(2, profile.getCompanyName());
            stmt.setString(3, profile.getLogoUrl());
            stmt.setString(4, profile.getIndustry());
            stmt.setString(5, profile.getAddress());
            stmt.setString(6, profile.getCity());
            stmt.setString(7, profile.getPincode());
            stmt.setString(8, profile.getContactEmail());
            stmt.setString(9, profile.getContactPhone());
            stmt.setInt(10, profile.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete an EmployerProfile by id
    public boolean deleteEmployerProfile(int id) {
        String sql = "DELETE FROM EmployerProfile WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all EmployerProfiles
    public List<EmployerProfile> getAllEmployerProfiles() {
        List<EmployerProfile> profiles = new ArrayList<>();
        String sql = "SELECT * FROM EmployerProfile";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                profiles.add(mapResultSetToEmployerProfile(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return profiles;
    }

    // Helper method to map ResultSet to EmployerProfile object
    private EmployerProfile mapResultSetToEmployerProfile(ResultSet rs) throws SQLException {
        return new EmployerProfile(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("company_name"),
                rs.getString("logo_url"),
                rs.getString("industry"),
                rs.getString("address"),
                rs.getString("city"),
                rs.getString("pincode"),
                rs.getString("contact_email"),
                rs.getString("contact_phone")
        );
    }
}
