package se.iths.johanna.bankapplikation.component;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountComponentTest {

    // Attribute
    private AccountComponent accountComponent;

    // Setup
    @BeforeEach
    public void setUp() {
        accountComponent = new AccountComponent();
    }

    //Balance start at 0
    @Test
    void balanceShouldBeZero() {
        //Assert
        assertEquals(0, accountComponent.getBalance());
    }

    // Deposit increase balance
    @Test
    void depositIncreaseBalance() {
        // Act
        accountComponent.deposit(100);

        //Assert
        assertEquals(100, accountComponent.getBalance());
    }

    // Withdraw decrease balance
    @Test
    void withdrawDecreaseBalance() {
        // Act
        accountComponent.withdraw(100);

        // Assert
        assertEquals(-100, accountComponent.getBalance());
    }

    // Deposit and withdraw
    @Test
    void depositAndWithdraw() {
        // Act
        accountComponent.deposit(500);
        accountComponent.withdraw(100);

        // Assert
        assertEquals(400, accountComponent.getBalance());
    }
}
