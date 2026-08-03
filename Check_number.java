
import java.util.Scanner;
public class Check_number {
    public static void main(String[] args) {
        float n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        n = sc.nextFloat();
       if (n>0){
        System.out.println("The number is positive");
       }
       else if (n<0){
        System.out.println("The number is negative");
       }
       else {
        System.out.println("The number is zero");
       }
    }
}