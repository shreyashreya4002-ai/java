package day4;

class AgeInvalidException extends Exception {

    public AgeInvalidException(String message) {
        super(message);
    }
}

public class Main {

    static void check(int age) throws AgeInvalidException {
        if (age < 18) {
            throw new AgeInvalidException("Age must be greater than or equal to 18");
        } else {
            System.out.println("You are eligible");
        }
    }

    public static void main(String[] args) {

        try {
            check(17);      // Change to 20 to test eligible case
        } catch (AgeInvalidException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Program ended successfully.");
    }
}