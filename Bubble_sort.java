public class Bubble_sort {
    public static void main(String[] args) {
        int a[] = {12,44,11,54,87,6,99,4,45};
        for(int i = 0;i<a.length-1;i++){
            for(int j = 0;j<a.length-1-i;j++){
                if(a[j]>a[j+1]){
                    int temp = a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println("Sortest Array");
        for(int i = 0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
}
