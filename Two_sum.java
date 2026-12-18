
import java.util.Scanner;

public class Two_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4,5,6,7,8,9};
        int target = sc.nextInt();
        int i = 0;
        int j = arr.length-1;
        while(i<=j){
            int ans = arr[i]+arr[j];
            if(ans==target){
                System.out.print("Elements are: "+arr[i]+" "+ arr[j]);
                break;
            }else if(ans>target){
                j--;
            }else{
                i--;
            }
        }

    }
}
