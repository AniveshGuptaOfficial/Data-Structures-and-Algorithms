import java.util.Scanner;

public class MaximumSubarrayProblem {
    static class Result {
        int sum;
        int start;
        int end;

        Result(int sum, int start, int end) {
            this.sum = sum;
            this.start = start;
            this.end = end;
        }
    }

    static Result midpointCrossSum(int[] arr, int low, int mid, int high) {
        int sum = 0;
        int leftSum = Integer.MIN_VALUE;
        int rightSum = Integer.MIN_VALUE;
        int leftIndex = mid;
        int rightIndex = mid + 1;

        for (int i = mid; i >= low; i--) {
            sum += arr[i];
            if (sum > leftSum) {
                leftSum = sum;
                leftIndex = i;
            }
        }

        sum = 0;
        for (int i = mid + 1; i <= high; i++) {
            sum += arr[i];
            if (sum > rightSum) {
                rightSum = sum;
                rightIndex = i;
            }
        }

        return new Result(leftSum + rightSum, leftIndex, rightIndex);
    }

    static Result leftRightMaximumSubarray(int[] arr, int low, int high) {
        if (low == high) {
            return new Result(arr[low], low, high);
        }

        int mid = (low + high) / 2;
        Result left = leftRightMaximumSubarray(arr, low, mid);
        Result right = leftRightMaximumSubarray(arr, mid + 1, high);
        Result cross = midpointCrossSum(arr, low, mid, high);

        if (left.sum >= right.sum && left.sum >= cross.sum) {
            return left;
        } else if (right.sum >= left.sum && right.sum >= cross.sum) {
            return right;
        } else {
            return cross;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        Result result = leftRightMaximumSubarray(arr, 0, n - 1);
        System.out.println("\nMaximum Subarray Sum: " + result.sum);
        System.out.println("Indices of Maximum Subarray: [" + result.start + ", " + result.end + "]");
        System.out.print("Elements of Maximum Subarray: ");
        for (int i = result.start; i <= result.end; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        scanner.close();
    }
}
