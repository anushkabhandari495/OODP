package oop;

public class Book implements Readable, Writable {

    @Override
    public void read() {
        System.out.println("Reading the book.");
    }

    @Override
    public void write() {
        System.out.println("Writing in the book.");
    }

    public static void main(String[] args) {

        Book book = new Book();

        book.read();
        book.write();
    }
}
