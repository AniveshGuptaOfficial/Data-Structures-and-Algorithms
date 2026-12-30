public class QuickSort {
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void printArray(int[] arr, int start, int stop) {
        for (int i = start; i <= stop; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int partition(int[] arr, int low, int high) {
        printArray(arr, low, high);
        int pivot = arr[low];
        int k = high;
        for (int i = high; i > low; i--) {
            if (arr[i] >= pivot) {
                swap(arr, i, k--);
            }
        }
        swap(arr, low, k);
        return k;
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int idx = partition(arr, low, high);
            quickSort(arr, low, idx - 1);
            quickSort(arr, idx + 1, high);
        }
    }

    public static void main(String[] args) {
        int[] arr = { 4, 3, 6, 9, 2, 4, 3, 1, 2, 1, 8, 9, 3, 5, 6 };
        quickSort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: ");
        printArray(arr, 0, arr.length - 1);
    }
}
