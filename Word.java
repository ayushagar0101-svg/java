import java.util.*;
public class Word {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int lower_count = 0;
        int upper_count = 0;
        int n = s.length();
        for(int i = 0;i<n;i++){
            char c = s.charAt(i);
            if(Character.isUpperCase(c)){
                upper_count++;
            }else{
                lower_count++;
            }
        }
        if(upper_count>n/2){
            System.out.println(s.toUpperCase());
        }else{
            System.out.println(s.toLowerCase());
        }
    }
}


