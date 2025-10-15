package klass15;
// Skapa ett interface som heter Vehicle med följande metoder:
// void start();
// void stop();
// void accelerate(double speed)
// void brake()

// Skapa två nya klasser, Car och Bicycle som implementerar Vehicle-interfacet.
// Implementera metoderna i varje klass så att de stämmer med Car och Bicycle.
// I main, skapa två objekt av klasserna och kör metoderna.
public class Main {
    public static void main(String[] args){
        Car car = new Car();
        Bicycle bicycle = new Bicycle();

        car.start();
        car.stop();
        car.accelerate(80);
        car.brake();

        bicycle.start();
        bicycle.stop();
        bicycle.accelerate(15);
        bicycle.brake();
    }
}
