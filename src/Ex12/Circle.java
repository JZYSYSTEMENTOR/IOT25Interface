package Ex12;

public class Circle extends Shape {
    private double radius;

    // Konstruktor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implementera den abstrakta metoden
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
