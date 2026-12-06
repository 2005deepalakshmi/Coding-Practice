import java.util.*;
public class rem_space{
     public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine();
        String reve = "";
        for(int i =0;i<=str.length()-1;i++){
            char ch = str.charAt(i);
            if(ch != ' '){
                reve = reve+ch;
            }
            
        }
        System.out.print(reve); 
     }
}