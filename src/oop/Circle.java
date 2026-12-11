package oop;

public class Circle extends Shape {

    @Override
    public double area() {

        double radius = 5;

        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Circle circle = new Circle();

        System.out.println("Circle area: " + circle.area());
    }
}
