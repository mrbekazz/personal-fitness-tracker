package Java;

abstract class Activity {
    private String name;
    private int duration;

    public Activity(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    public String getName() { return name; }
    public int getDuration() { return duration; }

    public abstract double calculateIntensity(User user);

    @Override
    public String toString() {
        return name + " (" + duration + " min)";
    }
}