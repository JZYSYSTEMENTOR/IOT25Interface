package Ex14;

public class Cat implements Soundable {
    
    // Överskriver metod
    @Override
    public void makeSound() {
        System.out.println("The cat caterwaul: meow meow!");
    }
}
