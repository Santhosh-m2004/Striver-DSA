
package Learn_the_Basics.Know_Basic_Math;
import java.util.*;

public class Count_all_Digits_of_a_Number {
    public static void main(String[] args) {
        int number = 0;
        int count=0;
        if(number==0){
            count=1;
        }else{
            int temp=number;
        
        while(temp>0){
            count++;
            temp=temp/10;
        }
        }
        System.out.println(count);
    }
}
