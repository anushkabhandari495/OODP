package oop;

public class Rectangle extends Shape {

    @Override
    public double area() {

        double length = 10;
        double width = 5;

        return length * width;
    }

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle();

        System.out.println("Rectangle area: " + rectangle.area());
    }
}
