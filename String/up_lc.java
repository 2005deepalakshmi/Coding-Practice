import java.util.*;
public class up_lc{
     public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine();
        int up = 0;
        int lc = 0;
        int d = 0;
         int sp = 0;
        for(int i =0;i<=str.length()-1;i++){
            char ch = str.charAt(i);
            if(ch>'A'&&ch<='z'){
                if(ch>=65 && ch<=90){
                up++;
            }
            else{
                lc++;
            }
            }
            else if(ch>='0' && ch<='9'){
                d++;
            }
            else{
                sp++;
            }
            
        }
        System.out.print(up+" "+lc+" "+d+" "+sp);


     }
}