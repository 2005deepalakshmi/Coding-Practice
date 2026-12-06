import java.util.*;
public class min_sum_sub{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int curMin = arr[0];
        int min = arr[0];
        for(int i =0;i<n;i++){
            curMin = Math.min(arr[i],curMin+arr[i]);
            min = Math.min(curMin,min);
        }
        System.out.print(min);
    }
}