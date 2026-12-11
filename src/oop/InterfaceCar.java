package oop;

public class InterfaceCar implements Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }

    public static void main(String[] args) {

        InterfaceCar car = new InterfaceCar();

        car.run();
    }
}
