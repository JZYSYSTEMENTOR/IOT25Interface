package Ex12;
// Skapa en abstract klass som heter Shape, i den klassen skapar du en abstract metod som heter calculateArea(). 
// Skapa två subklasser som heter Circle och Rectangle som extends Shape och lös att vi kan räkna ut arean.
public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println("The area of the circle is: " + circle.calculateArea());
        System.out.println("The area of the rectangle is: " + rectangle.calculateArea());
        
    }
}
