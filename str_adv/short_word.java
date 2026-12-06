import java.util.*;
public class short_word{
    public static void main(String[] args){
        Scanner sc  =  new Scanner(System.in);
        String str = sc.nextLine();
        String[] words = str.split(" ");
        String max = words[0];

        for(int i =1;i<words.length;i++){
            if(words[i].length() < max.length()){
                max = words[i];
            }

        }
        System.out.print(max);
    }
}