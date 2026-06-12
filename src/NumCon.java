import java.util.Scanner;

public class NumCon {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int sum =0;
        int x=0;
        for(x=0;x<=10;x++){
            System.out.println("enter number");
            int input=sc.nextInt();
            if (input>0){
                sum=sum+input;

            }
            if (input<0){
                break;
            }
            if (input==0){
                continue;
            }
        }
        System.out.println(sum);


    }
}
