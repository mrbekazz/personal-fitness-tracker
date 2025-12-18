package net.tracker;

public class WorkoutRoutine {
    private String routineName;
    private int durationMinutes;
    private double caloriesBurned;

   
    public WorkoutRoutine(String routineName, int durationMinutes, double caloriesBurned) {
        this.routineName = routineName;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
    }

   
    public String getRoutineName() { return routineName; }
    public void setRoutineName(String routineName) { this.routineName = routineName; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public double getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(double caloriesBurned) { this.caloriesBurned = caloriesBurned; }

   
    public void compareDuration(WorkoutRoutine other) {
        if (this.durationMinutes > other.durationMinutes) {
            System.out.println(this.routineName + " traning" + other.routineName + " longer than the workout");
        } else if (this.durationMinutes < other.durationMinutes) {
            System.out.println(other.routineName + " traning" + this.routineName + " longer than the workout");
        } else {
            System.out.println("The time for both exercises is the same");
        }
    }
}