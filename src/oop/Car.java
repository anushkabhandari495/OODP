
package oop;

public class Car extends Vehicle {

    @Override
    public void start() {
        System.out.println("Car started.");
    }

    public static void main(String[] args) {

        Car myCar = new Car();

        myCar.start();
    }
}
