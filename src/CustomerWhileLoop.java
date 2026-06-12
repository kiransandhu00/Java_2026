import java.util.Scanner;

public class CustomerWhileLoop {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int num = Sc.nextInt();

        if (num == 1) {
            System.out.println("english");
        } else if (num == 2) {
            System.out.println("french");
        } else if (num==3)
            {
                System.out.println("punjabi");

            }else{
            System.out.println("exit");
        }

          Scanner Sc1 = new Scanner(System.in);
        int num1 = Sc1.nextInt();

        if (num1 ==1 ) {
            System.out.println("account balance");
        } else if (num1== 2) {
            System.out.println("credit card detail");
        } else if(num ==3 )
            {
                System.out.println("talk to customer care");

            }else{
            System.out.println("exit");
        }


    }
    }


