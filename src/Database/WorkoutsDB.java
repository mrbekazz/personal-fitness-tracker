package Database;
import java.sql.*;
public class WorkoutsDB {
    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS workouts (" +
                "id SERIAL PRIMARY KEY, " +
                "user_id INT NOT NULL, " +
                "workout_name VARCHAR(100) NOT NULL, " +
                "workout_date DATE NOT NULL, " +
                "CONSTRAINT fk_user FOREIGN KEY (user_id) " +
                "REFERENCES users(id) ON DELETE CASCADE" +
                ")";
        try (Connection conn = ConnectionDB.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Workouts table ready!");
        }
    }
    public int addWorkout(int userId, String name, String date) {
        String sql = "INSERT INTO workouts (user_id, workout_name, workout_date) VALUES (?, ?, ?) RETURNING id";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, name);
            pstmt.setDate(3, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("Workout added successfully!");
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
    public void getAllWorkouts() {
        String sql = "SELECT * FROM workouts";
        try (Connection conn = ConnectionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | User ID: " +
                        rs.getInt("user_id") + " | " +
                        rs.getString("workout_name") + " | " +
                        rs.getDate("workout_date"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void updateWorkoutName(int id, String newName) {
        String sql = "UPDATE workouts SET workout_name = ? WHERE id = ?";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newName);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("Workout updated!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void deleteWorkout(int id) {
        String sql = "DELETE FROM workouts WHERE id = ?";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Workout deleted!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}