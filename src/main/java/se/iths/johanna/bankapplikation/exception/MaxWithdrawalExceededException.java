package se.iths.johanna.bankapplikation.exception;

public class MaxWithdrawalExceededException extends RuntimeException {
    // Constructor
    public MaxWithdrawalExceededException(String message) {
        super(message);
    }
}
