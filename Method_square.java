
import java.util.Scanner;

public class Method_square {
  static int square(int n){
    return n*n;
}
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number:");
    int n = sc.nextInt();
    int result = square(n);
    System.out.println("Square is:"+result);
  }
}
