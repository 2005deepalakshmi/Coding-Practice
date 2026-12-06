import java.util.*;
public class inter{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = new int[n];
        for(int i =0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int[] b = new int[m];
        for(int i =0;i<m;i++){
            b[i] = sc.nextInt();
        }
        int k =0;
        int temp[] = new int[10];
        for(int i =0;i<n;i++){
            for(int j =0;j<m;j++){
                if(a[i]==b[j]){
                    temp[k] = a[i];
                    k++;
                }
            }
        }
        for(int i =0;i<k;i++){
            System.out.print(temp[i]);
        }
        
        
        
        
    }
}