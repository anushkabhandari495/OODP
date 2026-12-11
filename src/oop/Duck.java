package oop;

public class Duck implements Swimable, Flyable {

    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }

    public static void main(String[] args) {

        Duck duck = new Duck();

        duck.swim();
        duck.fly();
    }
}
