package Ex15;

public class Bicycle implements Vehicle {
    private double speed;
    
    @Override 
    public void start() {
        System.out.println(" The cyclist jumps in the bike and starts to pedal.");

    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println("The bicycle stops.");
    
    }

    @Override
    public void accelerate(double amount) {
        speed += amount;
        System.out.println("Bicycle accelerate to " + speed + " km/h.");

    }

    @Override
    public void brake() {
        if (speed > 0) {
            speed -= 5;
            if (speed < 0) speed = 0;
            System.out.println("The bicycle slows down to " + speed + " km/h.");
        } else {
            System.out.println("The bicycle is still.");
        }
    }
}
