import java.util.Arrays;

public class CountingSort {
    public static int[] countingSort(int[] arr) {
        if (arr.length <= 1) {
            return arr.clone();
        }

        int min = arr[0];
        int max = arr[0];
        for (int value : arr) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }

        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];

        for (int value : arr) {
            count[value - min]++;
        }

        // Prefix sums for stable placement
        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        for (int i = arr.length - 1; i >= 0; i--) {
            int idx = arr[i] - min;
            output[--count[idx]] = arr[i];
        }

        return output;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 2, 2, 8, 3, 3, 1, -2, 0 };
        System.out.println("Original array: " + Arrays.toString(arr));
        int[] sorted = countingSort(arr);
        System.out.println("Sorted array  : " + Arrays.toString(sorted));
    }
}
