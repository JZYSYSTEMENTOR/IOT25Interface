package klass15;

public class Car implements Vehicle {
    public void start() {
        System.out.println("Car started");
    }

    public void stop() {
        System.out.println("car stopped");
    }

    public void accelerate(double speed) {
        System.out.println("Car acclerated to " + speed + " km/h");
    }

    public void brake() {
        System.out.println("Car brakes");
    }
}
