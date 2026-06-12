package May30;

public class CheckingAccount extends BankAccount {

    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance-amount;
            System.out.println("Withdrawn from Checking account : " + amount);
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient balance in Checking Account.");
        }
    }
}
