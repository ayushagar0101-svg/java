import java.util.*;
public class Half_rotate{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {2,3,4,5,6,7,8};
        int n = sc.nextInt();
        
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = n;i<arr.length;i++){
            list.add(arr[i]);
        }
        for(int i = 0;i<n;i++){
            list.add(arr[i]);
        }
        System.out.println(list);
    }
}