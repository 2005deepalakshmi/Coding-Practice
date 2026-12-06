import java.util.*;
public class rot_left{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        k = k%n;
        int temp[] = new int[n];
        for(int i =0;i<n;i++){
            temp[i] = arr[(i+k)%n];

        }
        for(int i =0;i<n;i++){
            System.out.print(temp[i]);
        }
    }
}