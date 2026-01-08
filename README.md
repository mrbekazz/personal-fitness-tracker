This project is a continuation of my initial Java fitness tracker application. In the first version, the program was mostly based on simple classes and direct method calls. In this iteration, I focused on making the code more structured and closer to real object-oriented design. I added an abstract class Activity to generalize different types of physical activities and moved common fields such as name and duration there. The WorkoutRoutine class now extends this abstract class and overrides the calculateIntensity() method, which allowed me to use polymorphism instead of hard-coded logic. I also improved the User class by overriding toString(), equals(), and hashCode() to make object comparison and output more meaningful. Instead of working with single workout objects, I introduced a list of workout routines and used it as a data pool. This made it possible to implement sorting by duration, searching workouts by name, and filtering high-intensity workouts using Java Streams. Overall, this version reflects my attempt to apply core OOP principles and improve code readability and flexibility compared to the initial implementation.

1. User Class Enhancement
Implemented toString(), equals(), and hashCode() methods.
This allows:
-meaningful object comparison
-safe usage in collections
-readable output for debugging and logging

2. Introduction of Abstract Class Activity
Created an abstract Activity class to represent any physical activity.
Encapsulates common properties:
-name
-duration
-Declares abstract method calculateIntensity(User user).

3. Inheritance and Polymorphism via WorkoutRoutine
WorkoutRoutine now extends Activity.
Implements its own version of calculateIntensity().

4. Data Pool and Collection-Based Logic
Introduced a List<WorkoutRoutine> as a centralized data pool.
Removed hard-coded comparisons between individual workouts.
This allows:
-sorting
-searching
-filtering
-without rewriting logic for each new routine.

Workouts are sorted by duration using:  Comparator.comparingInt(WorkoutRoutine::getDuration)

High-intensity workouts are filtered using Java Streams: 
routines.stream()
    .filter(r -> r.calculateIntensity(user) > threshold)

Workout intensity is calculated using the formula: (calories burned / user weight) / duration

Implemented case-insensitive keyword search for workout names.
This simulates real user interaction instead of static console output.

Conceptual Outcomes
Through this iteration, I applied and demonstrated:
-Data abstraction
-Inheritance
-Polymorphism
-Encapsulation
-Stream API usage
-Comparator-based sorting
-Object equality contracts
The project now reflects not just working code, but intentional design decisions.
