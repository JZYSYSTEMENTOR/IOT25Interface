package klass14;
// Skapa ett interface som heter Soundable med en abstract metod som heter makeSound()
// Skapa två nya klasser, Cat, Dog eller något annat djur som låter. Modifiera metoden makeSound.
public class Main {
    public static void main(String[] args){
        Cat cat = new Cat();
        Dog dog = new Dog();

        cat.MakeSound();
        dog.MakeSound();
        dog.Move();
    }
}
