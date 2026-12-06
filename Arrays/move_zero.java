import java.util.*;
public class move_zero{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum =0;
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int count =0;
        for(int i =0;i<n;i++){
            if(arr[i] != 0){
                arr[count] = arr[i];
                count++;
            }
        }
        while(n>count){
            arr[count] = 0;
            count++;
        }
        for(int i =0;i<n;i++){
            System.out.print(arr[i]);
        }
        
       
    }
}