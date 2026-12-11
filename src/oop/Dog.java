package oop;

public class Dog extends Animal {

    @Override
    public void sound() {
        System.out.println("Bark");
    }

    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.sound();
    }
}
