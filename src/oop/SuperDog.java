package oop;

public class SuperDog extends SuperAnimal {

    public SuperDog() {
        super();
        System.out.println("Dog created");
    }

    public static void main(String[] args) {

        SuperDog dog = new SuperDog();
    }
}
