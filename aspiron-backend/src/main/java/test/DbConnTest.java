package test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import db.DBConnection;  // your DBConnection class inside db package

public class DbConnTest {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null || conn.isClosed()) {
                System.err.println("Connection failed or returned null.");
                return;
            }
            System.out.println("Connected to: " + conn.getMetaData().getURL());

            // Test a simple query
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT 1")) {
                if (rs.next()) {
                    System.out.println("Test query OK -> " + rs.getInt(1));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
