import BankExceptions.BankExceptions;

import javax.swing.*;

public class Atm {
    static void main() {
        gotMainMenu();
    }
    private static Bank bank = new Bank();



    private static String input(String prompt){
        return JOptionPane.showInputDialog(prompt);
    }

    private static void print(String prompt){

    }


   private static String displayMenu(){
        return """
                1. Create An Account
                2.Deposit
                3.Check Balance
                4.Transfer
                5.Withdraw
                0. Exit""";
    }
    private static void gotMainMenu(){
        String prompt = input(displayMenu());
        switch(prompt){
            case "1" -> createAccount();
            case "2" -> deposit();
            case "3" ->  checkBalance();
            case "4" -> transfer();
            case "5" -> withdraw();
            case "0" -> System.exit(0);
            default -> input("Invalid Input");

        }
    }

    private static void withdraw() {
        int accountNumber = Integer.parseInt(input("Enter Your Account Number"));
        String pin = input("Enter Your Pin");
        double amount = Double.parseDouble(input("Enter the amount you wish to Withdraw"));
        try{
            bank.withdraw(accountNumber,amount,pin);
            print("Withdraw Succsfully");
        }catch (BankExceptions e){
            print(e.getMessage());
        }finally {
            gotMainMenu();
        }
    }

    private static void transfer() {
        int senderAccountNumber = Integer.parseInt(input("Enter Your Account Number"));
        double amount = Double.parseDouble(input("Enter the amount you wish to transfer"));
        int receiverAccountNumber = Integer.parseInt(input("Enter Receiver Account Number"));
        String pin = input("Enter Your Pin");

        try{
            bank.transfer(senderAccountNumber,amount,receiverAccountNumber,pin);
            print("Transfer Successful");
        }catch (BankExceptions e){
            print(e.getMessage());
        }finally {
            gotMainMenu();
        }

    }

    private static void checkBalance() {
        int accountNumber = Integer.parseInt(input("Enter Your Account Number"));
        String pin = input("Enter Your Pin");
        try{
            input("Your Balance is " + bank.getBalance(accountNumber,pin));
        }catch (BankExceptions e){
            print(e.getMessage());
        }finally {
            gotMainMenu();
        }

    }

    private static void deposit() {
        int accountNumber = Integer.parseInt(input("Enter Your Account Number"));
        double amount = Double.parseDouble(input("Enter the amount you wish to deposit"));
        try {
            bank.deposit(accountNumber, amount);
        }catch (BankExceptions e){
            print(e.getMessage());
        }finally {
            gotMainMenu();
        }
    }

    private static void createAccount() {
        String firstname = input("Enter Your First Name");
        String lastName = input("Enter Your Second Name");
        String pin = input("Enter to Set Your Pin");

        try{

        int accountNumber = bank.register(firstname,lastName,pin);
        input("Account Created Successfully");
        input("Account Number is " + accountNumber);

        }catch (BankExceptions e){
            e.printStackTrace();
        }
        finally {
            gotMainMenu();
        }
    }


}
