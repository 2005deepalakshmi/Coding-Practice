import java.util.*;
public class fir_rep{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum =0;
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
            
        }
        boolean visited[] = new boolean[n];
        for(int i =0;i<n;i++){
            if(visited[i]){
                continue;
            }
            int count =1;
            for(int j = i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.print(arr[i]);
                    
                    //count++;
                    //visited[j] = true;
                    return;
                }
            }
            //System.out.print(arr[i]+"->"+count+" ");
            
        }
       
    }
}