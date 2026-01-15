package Java;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class FitnessApp {
    private static final double INTENSITY_THRESHOLD = 0.08;

    private List<WorkoutRoutine> routines = new ArrayList<>(); // Data Pool

    public void start() {
        User user = new User("Bekzat", 18, 60.5);


        routines.add(new WorkoutRoutine("Morning Run", 30, 250));
        routines.add(new WorkoutRoutine("Gym Training", 60, 500));
        routines.add(new WorkoutRoutine("Evening Walk", 45, 120));
        routines.add(new WorkoutRoutine("Yoga Session", 20, 80));

        System.out.println("=== FITNESS TRACKER SYSTEM ===");
        System.out.println(user);

        //Sorting
        routines.sort(Comparator.comparingInt(WorkoutRoutine::getDuration));
        System.out.println("\n--- Sorted by duration (Shortest first) ---");
        for (WorkoutRoutine r : routines) System.out.println(r);

        //Searching
        String query = "Gym";
        System.out.println("\n--- Search Results for '" + query + "' ---");
        for (WorkoutRoutine r : routines) {
            if (r.getName().toLowerCase().contains(query.toLowerCase())) System.out.println("Found: " + r);
        }

        //Filtering
        System.out.println("\n--- High Intensity WorkoutsDB (> 200 kcal) ---");
        List<WorkoutRoutine> intense = routines.stream()
                .filter(r -> r.calculateIntensity(user) > INTENSITY_THRESHOLD)
                .collect(Collectors.toList());
        for (WorkoutRoutine r : intense) {
            System.out.println(
                    r + " | Intensity: " +
                            String.format("%.3f", r.calculateIntensity(user))
            );
        }
    }
}