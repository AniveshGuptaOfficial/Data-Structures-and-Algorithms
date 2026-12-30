import java.util.ArrayList;
import java.util.List;

public class SubsetSum {
    static void findSubsets(int[] nums, int index, int remaining, List<Integer> current, List<List<Integer>> results) {
        if (remaining == 0) {
            results.add(new ArrayList<>(current));
            return;
        }
        if (index == nums.length || remaining < 0) {
            return;
        }

        // Include nums[index]
        current.add(nums[index]);
        findSubsets(nums, index + 1, remaining - nums[index], current, results);
        current.remove(current.size() - 1);

        // Exclude nums[index]
        findSubsets(nums, index + 1, remaining, current, results);
    }

    public static void main(String[] args) {
        int[] nums = { 3, 34, 4, 12, 5, 2 };
        int target = 9;
        List<List<Integer>> results = new ArrayList<>();

        findSubsets(nums, 0, target, new ArrayList<>(), results);

        System.out.println("Target sum: " + target);
        if (results.isEmpty()) {
            System.out.println("No subsets found.");
        } else {
            System.out.println("Subsets summing to " + target + ":");
            for (List<Integer> subset : results) {
                System.out.println("  " + subset);
            }
        }
    }
}
