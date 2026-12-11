package oop;

public class C implements A, B {

    @Override
    public void show() {

        A.super.show();
        B.super.show();

        System.out.println("Show method from C.");
    }

    public static void main(String[] args) {

        C obj = new C();

        obj.show();
    }
}
