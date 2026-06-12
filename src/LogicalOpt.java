public class LogicalOpt {
    public static void main(String[] args) {
        int x = 100;
        int y =90;

        boolean a=x<y;
        boolean b=x>y;
        System.out.println(a && b);
        System.out.println(a||b);
        System.out.println(!a);


    }
}
