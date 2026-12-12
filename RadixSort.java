import java.util.Arrays;

class RadixSort {

    static void radixSort(int arr[]) {

        int max = arr[0];

        for (int x : arr) {
            if (x > max)
                max = x;
        }

        for (int place = 1; max / place > 0; place *= 10) {

            int output[] = new int[arr.length];
            int count[] = new int[10];

            for (int x : arr)
                count[(x / place) % 10]++;

            for (int i = 1; i < 10; i++)
                count[i] += count[i - 1];

            for (int i = arr.length - 1; i >= 0; i--) {
                int digit = (arr[i] / place) % 10;
                output[--count[digit]] = arr[i];
            }

            for (int i = 0; i < arr.length; i++)
                arr[i] = output[i];
        }
    }

    public static void main(String[] args) {

        int arr[] = {170, 45, 75, 90, 802, 24, 2, 66};

        radixSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}