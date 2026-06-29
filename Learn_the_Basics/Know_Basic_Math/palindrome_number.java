package Learn_the_Basics.Know_Basic_Math;

public class palindrome_number {
    public static boolean isPalindrome(int x) {
        int rem;
        int temp=x;
        int reversed=0;
        while(x>0){
            rem=x%10;
            reversed=(reversed*10)+rem;
            x=x/10;
        }
        return temp==reversed;
    }

    public static void main(String[] args) {
        int number = 1211;
        System.out.println(isPalindrome(number));
    }
}
