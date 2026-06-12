package June2;

import java.lang.reflect.Array;

public class ExpArray {
    static void main() {
        try{
        int[]arr ={1,2,3,4,5};
        System.out.println(arr[6]);
    }catch(Exception e){
        System.out.println(e);
    }finally {
            System.out.println("finally block executed");
        }
}}
