package se.iths.johanna.bankapplikation.service;

import org.springframework.stereotype.Service;
import se.iths.johanna.bankapplikation.component.AccountComponent;
import se.iths.johanna.bankapplikation.exception.InsufficientFundsException;
import se.iths.johanna.bankapplikation.exception.InvalidAmountException;
import se.iths.johanna.bankapplikation.exception.MaxWithdrawalExceededException;

@Service
public class ATMService {

    // Attribute
    private AccountComponent accountComponent;

    // Withdrawal limit
    private static final int MAX_WITHDRAWAL = 10000;

    // Constructor
    public ATMService(AccountComponent accountComponent) {
        this.accountComponent = accountComponent;
    }

    // Methods - Deposit money
    public void deposit(int amount) {

        // Rule: Amount must be > 0
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }

        // Process deposit
        accountComponent.deposit(amount);
    }

    // Methods - Withdraw money
    public void withdraw(int amount) {
        // Rule: Amount must be > 0
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }

        // Rule: Amount can't exceed max withdrawal limit
        if (amount > MAX_WITHDRAWAL) {
            throw new MaxWithdrawalExceededException("Withdrawal amount exceeds maximum limit.");
        }

        // Rule: Amount can't exceed current balance
        if (amount > accountComponent.getBalance()) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        // Process withdrawal
        accountComponent.withdraw(amount);
    }

    // Current balance
    public int getBalance() {
        return accountComponent.getBalance();
    }
}
