import java.util.*;
public class count_digit{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while(n>0){
            int digit = n%10;
            sum++;
            n = n/10;

        }
        System.out.print(sum);

    }
}