package klass15;

public class Bicycle implements Vehicle{
    public void start(){
        System.out.println("Bicycle started");
    }
    public void stop(){
        System.out.println("Bicycle stopped");
    }
    public void accelerate(double speed){
        System.out.println("Bicycle accelerated to " + speed + " km/h");
    }
    public void brake(){
        System.out.println("Bicycle brakes");
    }
}
