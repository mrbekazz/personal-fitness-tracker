package Java;

class WorkoutRoutine extends Activity {
    private double caloriesBurned;

    public WorkoutRoutine(String name, int duration, double caloriesBurned) {
        super(name, duration);
        this.caloriesBurned = caloriesBurned;
    }

    public double getCaloriesBurned() { return caloriesBurned; }

    @Override
    public double calculateIntensity(User user) {
        return (caloriesBurned / user.getWeight()) / getDuration();
    }


    @Override
    public String toString() {
        return super.toString()
                + " | Energy: " + caloriesBurned + " kcal";
    }
}