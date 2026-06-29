package Learn_the_Basics.Know_Basic_Math;
import java.util.*;
public class reverse_number {
    public static void main(String[] args) {
        int num=-1234;

        long r=0;

        while(num!=0){
            r=r*10+num%10;
            num/=10;
        }
        if(r>Integer.MAX_VALUE || r<Integer.MIN_VALUE){
            System.out.println("0");
        }else {
            System.out.println((int)r);
        }

        
    }
}
