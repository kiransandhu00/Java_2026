package May12;

import java.util.Scanner;

public class Vowels {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc. next();
 int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            if (ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u') {
                count++;
                System.out.println(count);
            }

        }



    }
}
