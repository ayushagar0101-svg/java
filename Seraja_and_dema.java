import java.util.*;
public class Seraja_and_dema {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int l = 0;
        int r = n-1;
        int s = 0;
        int d = 0;
        boolean turn = true;
 
        while(l <= r) {
            int val;
            if(arr[l] > arr[r]) {
                val = arr[l];
                l++;
            }
            else {
                val = arr[r];
                r--;
            }
            if(turn) {
                s += val;
            }
            else {
                d += val;
            }
            turn = !turn;
        }
 
        System.out.println(s + " " + d);
    }
}
