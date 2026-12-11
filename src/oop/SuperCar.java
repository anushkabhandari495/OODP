package oop;

public class SuperCar extends SuperVehicle {

    @Override
    public void start() {

        super.start();

        System.out.println("Car started.");
    }

    public static void main(String[] args) {

        SuperCar car = new SuperCar();

        car.start();
    }
}
