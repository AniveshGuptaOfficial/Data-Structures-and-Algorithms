import java.util.Arrays;

public class BinarySearch {
    static int recursiveBinarySearch(char[] array, int first, int last, char ele) {
        if (last >= first) {
            int middle = (first + last) / 2;
            if (array[middle] == ele) {
                return middle;
            }
            if (array[middle] > ele) {
                return recursiveBinarySearch(array, first, middle - 1, ele);
            }
            return recursiveBinarySearch(array, middle + 1, last, ele);
        }
        return -1;
    }

    public static void main(String[] args) {
        char[] array = { 'g', 'a', 'v', 'f', 'd' };
        Arrays.sort(array);
        char ele = 'v';
        int foundIndex = recursiveBinarySearch(array, 0, array.length - 1, ele);
        if (foundIndex == -1) {
            System.out.println("Element not found in the array");
        } else {
            System.out.println("Sorted array: " + Arrays.toString(array));
            System.out.println("Element found at index : " + foundIndex);
        }
    }
}
