import java.util.*;
public class gcd_lcm{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int lcm = (a*b)/gcd(a,b);
        int gcd1 = gcd(a,b);
        System.out.println(lcm);
        System.out.print(gcd1);
        
    }
    public static int gcd(int a,int b){
        while(b != 0){
            int temp = b;
            b = a%b;
            a = temp;

        }
        return a;


    }
}