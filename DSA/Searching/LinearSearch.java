public class LinearSearch {
    static int recursiveLinearSearch(int[] array, int size, int ele) {
        if (size == 0) {
            return -1;
        }
        if (array[size - 1] == ele) {
            return size - 1;
        }
        return recursiveLinearSearch(array, size - 1, ele);
    }

    public static void main(String[] args) {
        int[] array = { 1, 4, 7, 9, 16, 56, 70 };
        int ele = 9;
        int foundIndex = recursiveLinearSearch(array, array.length, ele);
        if (foundIndex == -1) {
            System.out.println("Element not found in the array");
        } else {
            System.out.println("Element found at index : " + foundIndex);
        }
    }
}
