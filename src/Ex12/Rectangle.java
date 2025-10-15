package Ex12;

public class Rectangle extends Shape {
    private double width;
    private double height;

    // Konstruktor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Implementera metoden från shape
    @Override
    public double calculateArea() {
        return width * height;
    }
}
