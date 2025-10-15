package Ex14;

public class Dog implements Soundable {
    
    // Överskriver metod
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof Woof!");
    }
}
