package Java;

import java.util.Objects;

class User {
    private String name;
    private int age;
    private double weight;

    public double getWeight() {
        return weight;
    }


    public User(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    //toString(), equals(), hashCode()
    @Override
    public String toString() {
        return "Java.User: " + name + " [" + age + " y.o., " + weight + " kg]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return age == user.age && Double.compare(user.weight, weight) == 0 && Objects.equals(name, user.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, weight);
    }
}
