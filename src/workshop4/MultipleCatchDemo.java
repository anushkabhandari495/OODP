package workshop4;

public class MultipleCatchDemo {

    public static void main(String[] args) {

        try {

            int numbers[] = {10, 20, 30};

            int result = 10 / 0;

            System.out.println(numbers[5]);

        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Cannot divide by zero.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception: Invalid array index.");
        }
        catch (Exception e) {
            System.out.println("General Exception occurred.");
        }

        System.out.println("Program completed successfully.");
    }
}
