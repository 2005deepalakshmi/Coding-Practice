import java.util.*;
public class pali{
     public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine();
        String temp = str;
        String reve = "";
        for(int i =str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            reve = reve+ch;
        }
        if(reve.equals(temp)){
            System.out.print("pali");
        }
        else{
            System.out.print("Not Pali");
        }


     }
}