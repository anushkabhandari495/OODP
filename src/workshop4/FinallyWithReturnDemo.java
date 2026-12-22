package workshop4;

public class FinallyWithReturnDemo {

    static int checkNumber() {

        try {
            System.out.println("Inside try block.");
            return 10;
        }
        catch (Exception e) {
            System.out.println("Exception occurred.");
            return 20;
        }
        finally {
            System.out.println("Finally block executed.");
        }
    }

    public static void main(String[] args) {

        int result = checkNumber();

        System.out.println("Returned value: " + result);
    }
}
