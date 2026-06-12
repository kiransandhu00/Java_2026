package May30;

public class SavingAccount extends BankAccount {

        public SavingAccount(double balance) {
            super(balance);
        }

        @Override
        void withdraw(double amount) {
            if (amount <= balance) {
                balance = balance-amount;
                System.out.println("Withdrawn from Savings account: " + amount);
                System.out.println("Balance: " + balance);
            } else {
                System.out.println("Insufficient balance in Savings Account.");
            }
        }
    }

