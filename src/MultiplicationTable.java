import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System .in);
        int a=sc.nextInt();

        for (int x=1;x<=10;x++){
            System.out.println( a + "X" +x + "=" +a*x);
        }

    }
}
