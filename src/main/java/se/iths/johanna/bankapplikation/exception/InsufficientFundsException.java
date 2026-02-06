package se.iths.johanna.bankapplikation.exception;

public class InsufficientFundsException extends RuntimeException {
    // Constructor
    public InsufficientFundsException(String message) {
        super(message);
    }
}
