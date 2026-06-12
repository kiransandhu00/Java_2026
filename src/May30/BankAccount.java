package May30;

public abstract class BankAccount {
        double balance;

        public BankAccount(double balance) {
            this.balance = balance;
        }


        public void deposit(double amount) {//concrete
            balance =balance+ amount;
            System.out.println("Deposited: " + amount);
            System.out.println("Balance: " + balance);
        }


        abstract void withdraw(double amount);


}
