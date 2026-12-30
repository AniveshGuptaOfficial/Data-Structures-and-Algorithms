import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetCoverApprox {
    // Greedy O(ln n)-Approximation algorithm for Set Cover
    static List<Integer> greedySetCover(Set<Integer> universe, List<Set<Integer>> subsets) {
        Set<Integer> uncovered = new HashSet<>(universe);
        List<Integer> chosen = new ArrayList<>();
        boolean[] used = new boolean[subsets.size()];

        while (!uncovered.isEmpty()) {
            int bestIndex = -1;
            int bestCount = 0;

            for (int i = 0; i < subsets.size(); i++) {
                if (used[i]) {
                    continue;
                }
                int count = 0;
                for (int element : subsets.get(i)) {
                    if (uncovered.contains(element)) {
                        count++;
                    }
                }
                if (count > bestCount) {
                    bestCount = count;
                    bestIndex = i;
                }
            }

            if (bestIndex == -1) {
                throw new IllegalStateException("Universe cannot be fully covered by the given subsets.");
            }

            used[bestIndex] = true;
            chosen.add(bestIndex);
            uncovered.removeAll(subsets.get(bestIndex));
        }

        return chosen;
    }

    public static void main(String[] args) {
        Set<Integer> universe = Set.of(1, 2, 3, 4, 5);
        List<Set<Integer>> subsets = List.of(
                Set.of(4, 1, 3),
                Set.of(2, 5),
                Set.of(1, 4, 3, 2),
                Set.of(5)
        );

        List<Integer> selected = greedySetCover(universe, subsets);
        System.out.println("Universe: " + universe);
        System.out.println("Selected subset indices: " + selected);
        for (int idx : selected) {
            System.out.println("  S" + idx + " = " + subsets.get(idx));
        }
    }
}
