import java.util.*;
public class odd_eve{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int odd = 0;
        int eve = 0;
        while(n>0){
            int digit = n%10;
            if(n%2 == 0){
                eve++;
            }
            else{
                odd++;
            }
            n = n/10;

        }
        System.out.print(eve);
        System.out.print(odd);

    }
}