package Java;
import Database.UserDB;
import Database.WorkoutsDB;
public class Main {
    public static void main(String[] args) {
        try {
            UserDB userDB = new UserDB();
            WorkoutsDB workoutsDB = new WorkoutsDB();
            userDB.createTable();
            workoutsDB.createTable();
            int userId = userDB.addUser("Aslan", "aslan@mail.com", "123");
            int workoutId = workoutsDB.addWorkout(userId, "Morning Run", "2026-01-16");
            System.out.println("\nUsers list:");
            userDB.getAllUsers();
            System.out.println("\nWorkouts list:");
            workoutsDB.getAllWorkouts();
            workoutsDB.updateWorkoutName(workoutId, "Evening Run");
            System.out.println("\nWorkouts after update:");
            workoutsDB.getAllWorkouts();
            workoutsDB.deleteWorkout(workoutId);
            System.out.println("\nWorkouts after deletion:");
            workoutsDB.getAllWorkouts();
            System.out.println("\nDB operations completed successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        FitnessApp app = new FitnessApp();
        app.start();
    }
}