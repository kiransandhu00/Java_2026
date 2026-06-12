package June2;

public class ExceptionTry {
    static void main() {
        try{
            String s = null;
            System.out.println(s.toUpperCase());

    }catch(Exception e){
            System.out.println(e);
            System.out.println("hello world");
        }
    }
}
