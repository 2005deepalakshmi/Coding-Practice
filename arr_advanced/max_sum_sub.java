import java.util.*;
public class max_sum_sub{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int curMax = arr[0];
        int max = arr[0];
        for(int i =0;i<n;i++){
            curMax = Math.max(arr[i],curMax+arr[i]);
            max = Math.max(curMax,max);
        }
        System.out.print(max);
    }
}