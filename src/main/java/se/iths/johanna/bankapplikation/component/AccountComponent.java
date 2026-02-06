package se.iths.johanna.bankapplikation.component;

import org.springframework.stereotype.Component;

@Component
public class AccountComponent {

    // Attribute
    private int balance = 0;

    // Deposit method
    public void deposit(int amount) {
        balance += amount;
    }

    // Withdraw method
    public void withdraw(int amount) {
        balance -= amount;
    }

    // Check balance method
    public int getBalance() {
        return balance;
    }
}
