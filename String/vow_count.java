import java.util.*;
public class vow_count{
     public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase();
        String reve = "";
        int vow = 0;
        int con=0;
        for(int i =0;i<=str.length()-1;i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch<='z'){
                if(ch=='a'||ch == 'e'||ch == 'i'||ch=='o'||ch == 'u'){
                    vow++;
                }
                else{
                    con++;
                }
            }
        }
        System.out.print(vow+" "+con);


     }
}