package net.tracker;

public class FitnessApp {
   
    public void start() {
      
        User student = new User("Bekzat", 18, 60);
        WorkoutRoutine run = new WorkoutRoutine("Morning run", 30, 250);
        WorkoutRoutine gym = new WorkoutRoutine("Gym", 60, 500);

     
        System.out.println("=== Personal Fitness Tracker Started ===");
        System.out.println(student.getInfo());
        
        System.out.println("\nList od shots:");
        System.out.println("- " + run.getRoutineName() + ": " + run.getDurationMinutes() + " minutes");
        System.out.println("- " + gym.getRoutineName() + ": " + gym.getDurationMinutes() + " minutes");

   
        System.out.println("\nСomparison result:");
        run.compareDuration(gym);
    }
}