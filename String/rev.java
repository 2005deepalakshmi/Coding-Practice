import java.util.*;
public class rev{
     public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine();
        String reve = "";
        for(int i =str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            reve = reve+ch;
        }
        System.out.print(reve);


     }
}