package May30;

public class BankAccountMain {
    public static void main(String[] args) {

        BankAccount saving = new SavingAccount(8000);
        saving.deposit(900);
        saving.withdraw(900);

        System.out.println();

        BankAccount checking = new CheckingAccount(6000);
        checking.deposit(8000);
        checking.withdraw(700);
    }
}
