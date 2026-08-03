
import java.util.Scanner;

public class Largest_element_array{
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number of elements: ");
     int n = sc.nextInt();
     System.out.println("Enter th elements: ");  
     int arr[] = new int[100];
     for(int i = 0; i<n;i++){
      arr[i] = sc.nextInt();
     }
       int largest = arr[0];
     for(int i = 0;i<n;i++){
     if(largest<arr[i]){
      largest = arr[i];
     }
     }
     System.out.println(largest+" is the largest element");
     int smallest = arr[0];
     for(int i = 0;i<n;i++){
     if(smallest>arr[i]){
      smallest = arr[i];
     }
     }
    System.out.println(smallest +" is the smallest element");
     sc.close();
    
}
}