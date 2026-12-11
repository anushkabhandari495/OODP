package oop;

public class Manager extends Employee {

    public void displayDepartment() {
        System.out.println("Department: Management");
    }

    public static void main(String[] args) {

        Manager manager = new Manager();

        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}
