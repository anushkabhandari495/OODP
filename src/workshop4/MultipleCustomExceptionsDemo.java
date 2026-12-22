package workshop4;

// First custom exception
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

// Second custom exception
class InvalidAttendanceException extends Exception {
    public InvalidAttendanceException(String message) {
        super(message);
    }
}

public class MultipleCustomExceptionsDemo {

    public static void main(String[] args) {

        int marks = 120;
        int attendance = 60;

        try {
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException(
                    "Marks must be between 0 and 100."
                );
            }

            if (attendance < 75) {
                throw new InvalidAttendanceException(
                    "Attendance must be at least 75%."
                );
            }

            System.out.println("Student is eligible.");

        }
        catch (InvalidMarksException e) {
            System.out.println("InvalidMarksException: " + e.getMessage());
        }
        catch (InvalidAttendanceException e) {
            System.out.println("InvalidAttendanceException: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
