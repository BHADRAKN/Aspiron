package test;

import dao.UserDAO;
import model.User;
import java.sql.Timestamp;
import java.util.List;

public class TestUserDAO {
    public static void main(String[] args) {
        try {
            UserDAO userDAO = new UserDAO();

            // 1. Create new user
            User u = new User(
                    0,
                    "Demo User",
                    "demo@example.com",
                    "secret",
                    "SEEKER",
                    new Timestamp(System.currentTimeMillis())
            );
            boolean created = userDAO.addUser(u);
            System.out.println("Created: " + created + " | ID: " + u.getId());

            // 2. Fetch by email
            User fetched = userDAO.getUserByEmail("demo@example.com");
            System.out.println("Fetched: " + fetched);

            // 3. Update
            fetched.setName("Demo User Updated");
            boolean updated = userDAO.updateUser(fetched);
            System.out.println("Updated: " + updated);

            // 4. List all
            List<User> all = userDAO.getAllUsers();
            System.out.println("All users:");
            all.forEach(System.out::println);

            // 5. Delete
            boolean deleted = userDAO.deleteUser(fetched.getId());
            System.out.println("Deleted: " + deleted);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
