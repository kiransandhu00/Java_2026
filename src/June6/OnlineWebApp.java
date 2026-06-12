package June6;

public class OnlineWebApp {
    void register() throws EmailNotVerified{
        throw new EmailNotVerified("email not verified");
       // System.out.println("email registered ");

    }

    void login()throws EmailNotVerified{
        register();
        System.out.println("logged in");

    }

    void shop()throws EmailNotVerified{
        login();
        System.out.println("added items to cart");

    }
    void payment()throws EmailNotVerified{
        shop();
        System.out.println("payment done");

    }

}
