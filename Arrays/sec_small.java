import java.util.*;
public class sec_small{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int larg = Integer.MAX_VALUE;
        int sec = Integer.MAX_VALUE;
        for(int i =0;i<n;i++){
            if(arr[i]<larg){
                sec = larg;
                larg = arr[i];
            }
            else if(arr[i]<sec && arr[i]!=larg){
                sec = arr[i];
            }
        }
    System.out.print(sec);
    }
}