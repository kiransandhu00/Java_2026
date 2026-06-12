import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner a= new Scanner(System.in);
        int num = a.nextInt();
        int fact=1;// factorial begins with one
        for(int i=1;i<=num;i++){
            fact*=i;
        }
        System.out.println(fact);
    }
}
