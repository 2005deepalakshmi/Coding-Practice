import java.util.*;
public class lar_digit{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int lar = Integer.MIN_VALUE;
        while(n>0){
            int digit = n%10;
            if(digit>lar){
                lar = digit;
            }
            n = n/10;

        }
        System.out.print(lar);

    }
}