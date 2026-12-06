import java.util.*;
public class rem_dup{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();

        }
        HashSet<Integer> set = new HashSet<>();
        for(int i =0;i<n;i++){
            set.add(arr[i]);

        }
        System.out.print(set);

    }
}
/*
import java.util.*;

public class rem_dup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        if (n > 0) {
            Arrays.sort(arr);
            int j = 0; // Index for unique elements
            
            for (int i = 1; i < n; i++) {
                if (arr[i] != arr[j]) {
                    j++;
                    arr[j] = arr[i];
                }
            }
            
            // Print unique elements
            for (int i = 0; i <= j; i++) {
                System.out.print(arr[i] + " ");
            }
        }
        sc.close();
    }
}
     */