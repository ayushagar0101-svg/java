
import java.util.Scanner;

public class pair {
    public static void main(String[] args) {
        int count = 0; 
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[100];
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        System.out.println("Enter the elements:");
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element which pair you want to searh:");
        int m = sc.nextInt();
        for(int i = 0;i<n;i++){
            if(arr[i]==m){
                count++;
                
            }
            
        }
         System.out.print("The number of pairs is: "+count/2);
        sc.close();
    }
}
