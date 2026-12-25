import java.util.Scanner;

public class Wa_to_long_words {
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        while(n1-->0){
        String word = sc.next();
        int n = word.length();
        if(n>10){
           System.out.println("" + word.charAt(0) + (n - 2) + word.charAt(n - 1));
        }else{
            System.out.println(word);
        }
        }
    }
}
