package se.iths.johanna.bankapplikation.exception;

public class InvalidAmountException extends RuntimeException {
    // Constructor
    public InvalidAmountException(String message) {
        super(message);
    }
}
