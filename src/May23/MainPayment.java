package May23;

public class MainPayment {
    static void main() {
        Payment creditPayment = new CreditPayment();//upcasting
       creditPayment.pay();

    }
}
