import java.util.Scanner;

public class Reverse_array {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the size of an array: ");
         int n = sc.nextInt();
         System.out.println("Enter the elements:");
         int arr[] = new int[100];
         for(int i = 0;i<n; i++){
            arr[i] = sc.nextInt();
         }
         System.out.print("Reversed array is: ");
        // int brr[] = new int[100];
         for(int i = n-1;i>=0;i--){
            //brr[i] += arr[i];
         System.out.print(arr[i] + " ");
         }
         sc.close();
    }
}
