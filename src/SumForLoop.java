import java.util.Scanner;

public class SumForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number ");
        int x = sc.nextInt();

        int sum = 0;

        while (x > 0) {
            int digit = x % 10;
            sum = sum + digit;
            x = x / 10;


        }
        System.out.printf("sum" +"=" + sum);
    }
}

