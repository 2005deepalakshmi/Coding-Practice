import java.util.*;
public class pan{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase();
        HashSet<Character> set = new HashSet<>();
            for(int i =0;i<str.length();i++){
                char ch = str.charAt(i);
                if(ch>='a' && ch<='z'){
                    set.add(ch);
                }
            }
            if(set.size()== 26){
                System.out.print("pan");
            }
            else{
                System.out.print("Not pan");
            }
    }
}