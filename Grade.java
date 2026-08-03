
import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the 1st subject marks");
         float m1 = sc.nextFloat();
         System.out.println("Enter the 2nd subject marks");
         float m2 = sc.nextFloat(); 
         System.out.println("Enter the 3rd subject marks");
         float m3 = sc.nextFloat();
         System.out.println("Enter the 4th subject marks");
         float m4 = sc.nextFloat();
         System.out.println("Enter the 5th subject marks");
         float m5 = sc.nextFloat();    
         float total = (m1+m2+m3+m4+m5)/5;
         System.out.println("The total percentage is: "+ total+"%");
         if(total>90){
            System.out.println("The student achive a A Grade");
         }
         else if(total>80 && total<=90){
            System.out.println("The student achive B Grade");
         }
         else if(total>70 && total<=80){
            System.out.println("The Student achive C Grade");
         }
         else {
            System.out.println("The student avhive C- Grade");
         }
    }
}
