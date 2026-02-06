package se.iths.johanna.bankapplikation.exception;

public class MaxWithdrawlExceededException extends RuntimeException {
    public MaxWithdrawlExceededException(String message) {
        super(message);
    }
}
