package May9;

import java.util.Scanner;

public class ArrayD {
    static void main() {
       // Scanner sc = new Scanner(System.in);
        int [][]marks={
                {1,2,3,},
                {4,6,5},
                {6,7,4}
        };
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            for(int j=0;j<4;j++){
                System.out.println("enter elements" +i+" " +j);
                //marks[i][j]=sc.nextInt();
               // sum=sum+marks[i][j];
                System.out.println("sum is" +" "+ sum);
            }

        }

        // highedt marks
        for(int i=0;i<marks.length;i++){
            int highest=marks[i][0];
            for (int j = 0; j < marks[i].length; j++) {
                if(marks[i][j]>highest){
                    highest = marks[i][j];
                }

            }
            System.out.println("student"+(i)+"highet marks "+highest);
        }


    }
}
