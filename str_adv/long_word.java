import java.util.*;
public class long_word{
    public static void main(String[] args){
        Scanner sc  =  new Scanner(System.in);
        String str = sc.nextLine();
        String[] words = str.split(" ");
        String max = "";

        for(int i =0;i<words.length;i++){
            if(words[i].length() > max.length()){
                max = words[i];
            }

        }
        System.out.print(max);
    }
}