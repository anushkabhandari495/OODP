
package workshop4;

import java.io.IOException;

public class ExceptionHierarchy {

    public static void main(String[] args) {

        /*
         * Java Exception Hierarchy:
         *
         * Object
         *   |
         * Throwable
         *   |
         *   |----------------------|
         *   |                      |
         * Error                 Exception
         *   |                      |
         *   |                 |----------|
         *   |                 |          |
         *   |          Checked       RuntimeException
         *   |          Exceptions         |
         *   |                 |           |
         *   |          IOException    ArithmeticException
         *   |          SQLException   NullPointerException
         *   |                         ArrayIndexOutOfBoundsException
         *   |
         *   OutOfMemoryError
         *   StackOverflowError
         */

        // Example of ArithmeticException
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled.");
        }

        // Example of NullPointerException
        try {
            String name = null;
            System.out.println(name.length());
        }
        catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        }

        // Example of IOException (Checked Exception)
        try {
            throw new IOException("File reading problem");
        }
        catch (IOException e) {
            System.out.println("IOException handled.");
        }

        // Example of Error
        try {
            throw new AssertionError("Example of Error");
        }
        catch (AssertionError e) {
            System.out.println("AssertionError handled.");
        }

        System.out.println("Exception hierarchy demonstrated.");
    }
}
