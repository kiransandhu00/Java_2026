public class IfElse {
    public static void main(String[] args) {
        boolean raining =false ;
        boolean sunny = false;
        boolean rainingHeavily = true;

        if (raining ) {
            if (rainingHeavily) {
                System.out.println("I will put on rain coat");
            }
            System.out.println("carry umbrella");
        } else if (sunny){
            System.out.println("carry shades");
        }else{
            System.out.println("I will stay home");
        }
    }
}
