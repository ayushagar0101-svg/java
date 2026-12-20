import java.util.Arrays;
import java.util.Scanner;

public class Sum_closest {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a number");
      int target = sc.nextInt();
        int nums[] = {1,2,-1,-4};
        Arrays.sort(nums);

        int best = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {

            int first = i + 1;
            int last = nums.length - 1;

            while (first < last) {

                int sum = nums[i] + nums[first] + nums[last];

                if (Math.abs(sum - target) < Math.abs(best - target)) {
                    best = sum;
                }

                if (sum == target) {
                    // return sum;
                    System.out.println(sum);
                } else if (sum > target) {
                    last--;
                } else {
                    first++;
                }
            }
        }

        // return best;
        System.out.println(best);
    }
}
