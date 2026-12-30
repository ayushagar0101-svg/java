import java.util.*;
public class soilder_and_banana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int w = sc.nextInt();
        int totalCost = (w * (w + 1) / 2) * k;
        if (totalCost > n) {
            System.out.println(totalCost - n);
        } else {
            System.out.println(0);
        }
    }

}
