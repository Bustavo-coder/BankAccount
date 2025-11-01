import BankExceptions.InsufficientFunds;
import BankExceptions.InvalidAmount;
import BankExceptions.InvalidPassword;

public class Account{
    private double balance;
    private String pin;
    private String name;
    private int accountNumber;

    public Account(String firstName,String lastName,String pin, int accountNumber){
        this.pin = pin;
        this.name = firstName + lastName;
        this.accountNumber = accountNumber;
    }

    public double getBalance(String pin) {
        validatePassword(pin);
        return balance;
    }

    public void deposit(double amount) {
        validateAmount(amount);
        this.balance += amount;

    }

    public void withdrawal(double amount, String pin) {
        validateWithdrawalMethod(amount);
        validatePassword(pin);
        balance -= amount;
    }
    public void forgetPassword(String firstName, String lastName, int accountNumber, String newPin) {
        validateChangePassword(firstName,lastName,accountNumber);
        this.pin = newPin;
    }

    private void validateAmount(double amount){
        if (amount < 100) throw  new InvalidAmount("Invalid Amount can not deposit below 100");
    }

    private void validateWithdrawalMethod(double amount){
        if(amount > balance) throw  new InsufficientFunds("Insufficient Funds");
    }
    private void validatePassword(String pin){
        if(!this.pin.equals(pin)) throw new InvalidPassword("Invalid Password");
    }

   private void validateChangePassword(String firstName, String lastName, int accountNumber){
        String name = firstName + lastName;
       if(!(this.name.equals(name) && this.accountNumber == accountNumber)) throw new InvalidPassword("Invalid");;
   }


}