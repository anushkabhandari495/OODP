package oop;

public class WashingMachine extends Appliance {

    @Override
    public void operate() {
        System.out.println("Washing machine is washing clothes.");
    }

    public static void main(String[] args) {

        WashingMachine machine = new WashingMachine();

        machine.turnOn();
        machine.operate();
    }
}
