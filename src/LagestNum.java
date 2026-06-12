import java.util.Scanner;

public class LagestNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int x=sc.nextInt();
        int y =sc.nextInt();
        int z =sc.nextInt();


        if (x>=y &&x>=z) {
            System.out.println(x + "x is greater");
        } else if(y>=x &&y>=z){
                System.out.println(y +"y is greater");

         }

        else{
            System.out.println(z+"z is greatest");
        }



    }


}



