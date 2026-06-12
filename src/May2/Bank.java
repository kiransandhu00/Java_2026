package May2;

public class Bank {
    Double bankBalance;
    String customerName;


    Bank(Double bankBalance,String customerName){
        this.bankBalance=bankBalance;
        this.customerName=customerName;

    }
    void printDetails(){
        System.out.println("bank balance is:" +bankBalance  +"and " +"customer name is" +customerName);
    }
}
