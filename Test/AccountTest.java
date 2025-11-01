import BankExceptions.BankExceptions;
import BankExceptions.InsufficientFunds;
import BankExceptions.InvalidAmount;
import BankExceptions.InvalidPassword;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest{
    Account basitAccount;
    @BeforeEach
    public void setUp(){
        int accountNumber = 1;
        basitAccount = new Account("First Name","Last Name","CorrectPin",accountNumber);
    }
    @Test
    @DisplayName("test that when account is created my balance is zero")
    public void test_EmptyBalance(){
        assertEquals(0, basitAccount.getBalance("CorrectPin"));

    }
    @Test
    @DisplayName("test that when i deposit money to my acct my balance increase")
    public void test_Deposit(){
        basitAccount.deposit(200);
        assertEquals(200,basitAccount.getBalance("CorrectPin"));
    }

    @Test
    @DisplayName("test that i can not deposit below 100 to my account")
    public void test_MinDeposit(){
        assertThrows(InvalidAmount.class , ()-> basitAccount.deposit(90));
    }
    @Test
    @DisplayName("test that when i deposit 2h and i deposited and another 4h my account balance increase to 6h")
    public void deposit_2H_nd_4h(){
        basitAccount.deposit(200);
        basitAccount.deposit(400);
        assertEquals(600,basitAccount.getBalance("CorrectPin"));
    }
    @Test
    @DisplayName("test that i cannot deposited a negative Amount")
    public void negative_Amount(){
        assertThrows(InvalidAmount.class,()->basitAccount.deposit(-100));
    }
    @Test
    @DisplayName("test that when i add 200 and i withdraw 100 by acct remain 100")
    public void test_Withdrawal(){
        basitAccount.deposit(200);
        basitAccount.withdrawal(100,"CorrectPin");
        assertEquals(100,basitAccount.getBalance("CorrectPin"));
        }
        @Test
    @DisplayName("test that when i deposited 200 and i tried withdrawling 500")
    public void deposit_2H_Commot_5H(){
        basitAccount.deposit(200);
        assertThrows(InsufficientFunds.class,()-> basitAccount.withdrawal(500,"CorrectPin"));
        }

        @Test
    @DisplayName("test that when i withdrawal with incorrect password")
    public void withdrawal_WithIncorrectPin(){
            basitAccount.deposit(200);
            assertThrows(InvalidPassword.class, ()-> basitAccount.withdrawal(100, "wrong pin"));
        }
        @Test
        @DisplayName("test that i cannot get balance with wrong password")
    public void Incorrect_WithdrawalPassword(){
        basitAccount.deposit(500);
        assertThrows(InvalidPassword.class, ()-> basitAccount.getBalance("wrong Pin"));
        }


        @Test
        @DisplayName("test that when i foeget my pin")
        public void forget_password(){
        basitAccount.deposit(300);
        int accountNumber = 1;
        basitAccount.forgetPassword("First Name","Last Name",accountNumber,"New Password");
        basitAccount.withdrawal(150,"New Password");
        assertEquals(150, basitAccount.getBalance("New Password"));
        }

        @Test
    @DisplayName("test that when i tried change Password With Invalid accountNumber")
    public void change_WithWrongAccountNumber(){
            int wrongAccountNumber = 2;
            assertThrows(InvalidPassword.class,()->basitAccount.forgetPassword("First Name","Last Name",wrongAccountNumber,"New Pin"));
        }




}