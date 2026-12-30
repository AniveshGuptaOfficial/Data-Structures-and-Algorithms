public class MergeSort {
    static void printArray(int[] arr, int l1, int r1) {
        for (int i = l1; i <= r1; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void merge(int[] arr, int l, int m, int r) {
        printArray(arr, l, r);
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++) {
            left[i] = arr[l + i];
        }
        for (int j = 0; j < n2; j++) {
            right[j] = arr[m + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = left[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = right[j];
            j++;
            k++;
        }

        printArray(arr, l, r);
    }

    static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    public static void main(String[] args) {
        int[] arr = { 12, 70, 11, 100, 90, 2, 13, 5, 6, 7 };
        System.out.println("Given array is ");
        printArray(arr, 0, arr.length - 1);
        mergeSort(arr, 0, arr.length - 1);
        System.out.println("\nSorted array is ");
        printArray(arr, 0, arr.length - 1);
    }
}
