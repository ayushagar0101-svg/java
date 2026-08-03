import java.util.*;
public class Count_word_sentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sentence: ");
        String sentence = sc.nextLine();
        String[] words = sentence.trim().split("\\s+");
        System.out.println("Number of words are "+words.length);
    }
}
