package se.iths.johanna.bankapplikation.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.iths.johanna.bankapplikation.component.AccountComponent;
import se.iths.johanna.bankapplikation.exception.InsufficientFundsException;
import se.iths.johanna.bankapplikation.exception.InvalidAmountException;
import se.iths.johanna.bankapplikation.exception.MaxWithdrawalExceededException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ATMServiceTest {
    // Attribute
    @Mock
    AccountComponent accountComponent;

    @InjectMocks
    ATMService atmService;

    // Invalid amount
    @Test
    public void depositShouldThrowInvalidAmountExceptionWhenAmountIsZeroOrNegative() {
        // Assert
        assertThrows(InvalidAmountException.class, () -> atmService.deposit(0));
        assertThrows(InvalidAmountException.class, () -> atmService.deposit(-100));
    }

    // Exceed limit
    @Test
    public void withdrawalShouldThrowMaxWithdrawalExceededExceptionWhenAmountExceedsMaxWithdrawal() {

        // Assert
        assertThrows(MaxWithdrawalExceededException.class, () ->
                atmService.withdraw(11000));
    }

    // Balance too low
    @Test
    public void withdrawalShouldThrowInsufficientFundsExceptionWhenAmountExceedsBalance() {

        //Arrange
        when(accountComponent.getBalance()).thenReturn(50);

        // Assert
        assertThrows(InsufficientFundsException.class, () -> atmService.withdraw(100));
    }

    // Process deposit
    @Test
    public void depositShouldWorkWhenAmountIsValid() {
        // Act
        atmService.deposit(100);

        // Assert
        verify(accountComponent).deposit(100);
    }

    // Process withdrawal
    @Test
    public void withdrawShouldWorkWhenAmountIsValid() {
        //Arrange
        when(accountComponent.getBalance()).thenReturn(1000);

        // Act
        atmService.withdraw(100);

        // Assert
        verify(accountComponent).withdraw(100);
    }

    // Current balance
    @Test
    public void getBalanceShouldReturnValueFromAccountComponent() {
        // Arrange
        when(accountComponent.getBalance()).thenReturn(1000);

        // Act
        int balance = atmService.getBalance();

        // Assert
        assertEquals(1000, balance);
    }
}
