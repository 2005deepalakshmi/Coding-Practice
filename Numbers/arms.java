import java.util.*;
public class arms{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int arm =0;
        int temp = n;
        int count =0;
        while(n>0){
            int digit = n%10;
            count++;
            n = n/10;

        }
        n = temp; 
        while(n>0){
            int digit = n%10;
            arm = arm+(int)Math.pow(digit,count);
            n = n/10;
        }
        if(temp == arm){
            System.out.print("arm");
        }
        else{
            System.out.print("Not Arm");
        }
    }
}