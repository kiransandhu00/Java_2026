package June6;

import java.util.Scanner;

public class Exception {
    static void main() {
        Scanner sc =new Scanner(System.in);
        int age =sc.nextInt();
        try {
            if (age < 18) {
                throw new InvalidAgeException("age is not valid");
            }

            System.out.println("driving booked");
        } catch (InvalidAgeException e) {
            throw new RuntimeException(e);
        }


    }

}
