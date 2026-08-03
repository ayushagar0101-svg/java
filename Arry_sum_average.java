import java.util.Scanner;

public class Arry_sum_average {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter the numbr of elements: ");
          int n = sc.nextInt();
          System.out.println("Enter the elements:");
          int arr[] = new int[100];
          for(int i= 0;i<n;i++){
            arr[i] = sc.nextInt();
          }
          float sum = 0;
          for(int i =0;i<n;i++){
            sum += arr[i]; 
          }
          System.out.println("The sum of all elements of arry is "+sum);
          float avg = sum/n;
          System.out.println("the average is "+ avg);
          sc.close();
    }
}
