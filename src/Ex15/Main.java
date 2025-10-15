package Ex15;

public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle();

        // Testar bilen
        System.out.println("============ CAR ============");
        bicycle.start();
        bicycle.accelerate(50);
        bicycle.brake();
        bicycle.stop();

        // Testar cykeln
        System.out.println("============ BICYCLE ============");
        bicycle.start();
        bicycle.accelerate(35);
        bicycle.brake();
        bicycle.stop();
        
    }
}
