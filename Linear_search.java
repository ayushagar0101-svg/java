
import java.util.Scanner;

public class Linear_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int n = sc.nextInt();
        System.out.println("Enter ther elements:");
        int arr[] = new int[100];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element that you want to seach:");
        int key = sc.nextInt();
        int found = 0;
        for (int i = 0;i<n;i++){
            if(arr[i] == key){
                System.out.println("Element is found at index "+i);
                found = 1;    
                break;
            }
        }
            if(found == 0){
                System.out.println("Element not found"); 
            }
            
        sc.close();
    }
}
