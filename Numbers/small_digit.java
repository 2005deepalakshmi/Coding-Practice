import java.util.*;
public class small_digit{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int small = Integer.MAX_VALUE;
        while(n>0){
            int digit = n%10;
            if(digit<small){
                small = digit;
            }
            n = n/10;
        }
        System.out.print(small);

    }
}