import java.util.*;
public class anagram{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        char str1[] = s1.toCharArray();
        char str2[] = s2.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        if(Arrays.equals(str1,str2)){
            System.out.print("Anagram");
        }
        else{
            System.out.print("Not anagram");
        }



    }
}