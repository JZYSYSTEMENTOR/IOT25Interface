package Ex15;

public class Car implements Vehicle {
    private double speed;
    private boolean engineOn;

    // Överskriver metod
    public void start() {
        engineOn = true;
        System.out.println("The car starts the engine.");

    }

    @Override
    public void stop() {
        speed = 0;
        engineOn = false;
        System.out.println("The car stops and turns of the engine.");

    }

    @Override
    public void accelerate(double amount) {
        if (engineOn) {
            speed += amount;
            System.out.println("The car accelerate to " + speed + " km/h.");
        } else {
            System.out.println("The engine is off! Start the car first.");
        }
    }
    @Override
    public void brake() {
        if (speed > 0) {
            speed -= 10;
            if (speed < 0)
                speed = 0;
            System.out.println("The cars slows down to " + speed + " km/h.");
        } else {
            System.out.println("The car is already still.");
        }
    }

}
