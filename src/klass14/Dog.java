package klass14;

public class Dog implements Soundable, Move{

    @Override
    public void MakeSound() {
        System.out.println("Woof!");
    }

    @Override
    public void Move() {
        System.out.println("is moving with speed of " + speed + " km/h");
    }   
}
