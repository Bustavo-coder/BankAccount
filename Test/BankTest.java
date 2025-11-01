import BankExceptions.AccountDoesNotExist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {
    private Bank gtBank;
    @BeforeEach
    public void setUp(){
        gtBank = new Bank();
    }

    @Test
    @DisplayName("test that my bank Has No customers")
    public void noCustomers(){
        assertTrue(gtBank.isEmpty());
    }
    @Test
    @DisplayName("test that when i register an account my account has customer")
    public void OneCustomer(){
        gtBank.register("First Name","Last Name", "Pin");
        assertFalse(gtBank.isEmpty());
    }
    @Test
    @DisplayName("test that when my customer create account he has an account number")
    public void depositToBankAccount(){
            int accountNumber = gtBank.register("First Name","Last Name", "Pin");
            assertEquals(1, accountNumber);
    }

    @Test
    @DisplayName("test that when my customer create account he deposit into 5h to is account")
    public void deposit_withAccountNumber(){
        int accountNumber = gtBank.register("First Name","Last Name", "Pin");
        gtBank.deposit(accountNumber,500);
        assertEquals(500, gtBank.getBalance(accountNumber,"Pin"));
    }

    @Test
    @DisplayName("Test that when my bank have two customer i can deposit 300 ,500 respectively to their account")
    public void twoCustomers(){
        int firstCustomer =  gtBank.register("First Name","Last Name", "Pin1");
        int secondCustomer = gtBank.register("First Name","Last Name", "Pin2");
        gtBank.deposit(firstCustomer,300);
        gtBank.deposit(secondCustomer,500);
        assertEquals(500,gtBank.getBalance(secondCustomer,"Pin2"));
        assertEquals(300,gtBank.getBalance(firstCustomer,"Pin1"));
    }

    @Test
    @DisplayName("test that when my customer tried to deposit to account that does not exit")
    public void NonExistingCustomers(){
        int firstCustomer =  gtBank.register("First Name","Last Name", "Pin1");
        assertThrows(AccountDoesNotExist.class,()-> gtBank.deposit(41111,500));
    }

    @Test
    @DisplayName("test that when my customer tried getbalance with a wrong accountNumber")
    public void NonExistingBalanceCustomers(){
        assertThrows(AccountDoesNotExist.class, ()-> gtBank.getBalance(477777,"wrongPin"));
    }

    @Test
    @DisplayName("test that my customer can withdrawal His Account")
    public void customerWithdraw(){
        int firstCustomer =  gtBank.register("First Name","Last Name", "Pin1");
        int secondCustomer = gtBank.register("First Name","Last Name", "Pin2");
        gtBank.deposit(firstCustomer,300);
        gtBank.deposit(secondCustomer,500);
        gtBank.withdraw(firstCustomer,300,"Pin1");
        assertEquals(0,gtBank.getBalance(firstCustomer,"Pin1"));
    }
    @Test
    @DisplayName("test that when my customers have money in his account he can transfer to another account")
    public void CustomerTransfer(){
        int firstCustomer =  gtBank.register("First Name","Last Name", "Pin1");
        int secondCustomer = gtBank.register("First Name","Last Name", "Pin2");
        gtBank.deposit(firstCustomer,300);
        gtBank.deposit(secondCustomer,500);
        gtBank.transfer(firstCustomer,300,secondCustomer,"Pin1");
        assertEquals(0,gtBank.getBalance(firstCustomer,"Pin1"));
        assertEquals(800,gtBank.getBalance(secondCustomer,"Pin2"));
    }


}