import java.util.*;
public class TryCatchExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        try {
            int ans = n / m;
            System.out.println(ans);
        } catch (ArithmeticException e) {
            System.out.println("Infinite");
        }
        System.out.println("The program is run succesfully");
    }
}
