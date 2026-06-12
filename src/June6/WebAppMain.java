package June6;

public class WebAppMain {
    static void main() {
        OnlineWebApp app= new OnlineWebApp();
        try {
            app.payment();
        } catch (EmailNotVerified e) {
            System.out.println(e.getMessage());
        }



    }
}
