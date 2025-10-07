// 1. Define your custom exception
class AgeValidationException extends Exception {
    public AgeValidationException(String message) {
        super(message);
    }
}

// 2. Use it
public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            checkVotingAge(15);
        } catch (AgeValidationException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }

    public static void checkVotingAge(int age) throws AgeValidationException {
        if (age < 18) {
            throw new AgeValidationException("You must be 18 or older to vote.");
        }
        System.out.println("You are eligible to vote.");
    }
}
