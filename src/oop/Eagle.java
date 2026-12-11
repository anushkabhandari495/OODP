package oop;

public class Eagle extends EatingAnimal implements Flyable {

    @Override
    public void fly() {
        System.out.println("Eagle is flying.");
    }

    public static void main(String[] args) {

        Eagle eagle = new Eagle();

        eagle.eat();
        eagle.fly();
    }
}