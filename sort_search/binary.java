import java.util.*;
public class binary{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        boolean found = false;
        int key = sc.nextInt();
        int res = binary1(arr,key);
        if(res == -1){
            System.out.print("NOt found");
        }
       else{
        System.out.print(res+1);
       }
    }
    public static int binary1(int arr[],int key){
        int left = 0;
        int right = arr.length-1;
        while(left <= right){
            int mid = (left+right)/2;
            if(arr[mid] == key){
                return mid;
            }
            else if(arr[mid]>key){
                right = mid-1;
            }
            else{
                left = mid+1;
            }
            
        }
        return -1;
    }
}