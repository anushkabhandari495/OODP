package oop;

public interface B {

    default void show() {
        System.out.println("Show method from B.");
    }
}
