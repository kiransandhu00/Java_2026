package May26;

public class BankAcc {
    public String name;
    private int accountNumber;
    private double balance;

    public BankAcc(String name,int accountNumber,double balance){
        this.name=name;
        int accNum = 0;
        this.accountNumber=accNum;
        this.balance=balance;
    }



    public void deposit( double amount){
        if (amount>0){
            balance=balance+amount;
            System.out.println("deposited");
        }else{
            System.out.println("invalid");
        }
    }
    public void withdraw( double amount){
        if (amount>0){
            balance=balance-amount;
            System.out.println("deposited");
        }else{
            System.out.println("invalid");
        }
    }

    public double getBalance() {
        return balance;
    }
    void show(){
        System.out.println("Account holder name  ;" +name );
        System.out.println("Bank Account ;" +accountNumber );
        System.out.println("Bank Balance ;" +balance );
    }
}
