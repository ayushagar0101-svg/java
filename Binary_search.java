
import java.util.Scanner;

public class Binary_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {10,20,30,40,50,60,70,80,90,100};
        System.out.println("Enter th number to search:");
        int key = sc.nextInt();         
        int low = 0;
        int found =0;
        int high = arr.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==key){
                System.out.println("Element found at index " + mid);
                found++;
                break;
            }
            else if(arr[mid]<key){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        if(found==0){
        System.out.println("Element not found");
        sc.close();
        }
    }
}
