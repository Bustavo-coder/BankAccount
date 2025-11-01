import BankExceptions.AccountDoesNotExist;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private int numberOfCustomers;
    private final List <Account> accounts = new ArrayList<>();
    public boolean isEmpty() {
        return numberOfCustomers == 0;
    }

    public int register(String firstName, String lastName, String pin) {
        int accountNumber = generateAccountNumber();
        accounts.add(new Account(firstName,lastName,pin, accountNumber));
        numberOfCustomers++;
        return accountNumber;
    }

    private int generateAccountNumber(){
        return numberOfCustomers + 1;
    }


    public void deposit(int accountNumber, double amount) {
        validateAccountNumber(accountNumber);
        accounts.get(accountNumber-1).deposit(amount);
    }

    public double getBalance(int accountNumber,String pin){
        validateAccountNumber(accountNumber);
       return accounts.get(accountNumber-1).getBalance(pin);
    }


    public void withdraw(int accountNumber, double amount , String pin) {
        validateAccountNumber(accountNumber);
        accounts.get(accountNumber-1).withdrawal(amount,pin);
    }


    private void validateAccountNumber(int accountNumber){
        if(accountNumber < 1 || accountNumber > numberOfCustomers) throw new AccountDoesNotExist("Account Does Not Exist");
    }

    public void transfer(int senderAccountNumber, double amount , int receiverAccountNumber, String senderAccountPin) {
        validateAccountNumber(senderAccountNumber);
        validateAccountNumber(receiverAccountNumber);
        withdraw(senderAccountNumber,amount,senderAccountPin);
        deposit(receiverAccountNumber,amount);
    }

    private Account findAccountbyAccountNumber(int accountNumber){
        validateAccountNumber(accountNumber);
        return accounts.get(accountNumber -1);
    }

}
