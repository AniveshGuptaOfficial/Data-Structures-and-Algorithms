import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class KnapsackBranchAndBound {
    static class Item {
        int id;
        int weight;
        int value;
        double ratio;

        Item(int id, int weight, int value) {
            this.id = id;
            this.weight = weight;
            this.value = value;
            this.ratio = (double) value / weight;
        }
    }

    static class Node {
        int level;
        int profit;
        int weight;
        double bound;
        List<Integer> items;

        Node(int level, int profit, int weight, List<Integer> items) {
            this.level = level;
            this.profit = profit;
            this.weight = weight;
            this.items = items;
        }
    }

    static double computeUpperBound(Node node, int n, int capacity, Item[] items) {
        if (node.weight >= capacity) {
            return 0;
        }
        double bound = node.profit;
        int totalWeight = node.weight;
        int j = node.level;

        while (j < n && totalWeight + items[j].weight <= capacity) {
            totalWeight += items[j].weight;
            bound += items[j].value;
            j++;
        }
        if (j < n) {
            bound += (capacity - totalWeight) * items[j].ratio;
        }
        return bound;
    }

    static void solve(Item[] items, int capacity, boolean useLifo) {
        int n = items.length;
        int maxProfit = 0;
        List<Integer> bestItems = new ArrayList<>();

        Node root = new Node(0, 0, 0, new ArrayList<>());
        root.bound = computeUpperBound(root, n, capacity, items);

        Deque<Node> stack = new ArrayDeque<>();
        Queue<Node> queue = new ArrayDeque<>();
        if (useLifo) {
            stack.push(root);
        } else {
            queue.add(root);
        }

        while (useLifo ? !stack.isEmpty() : !queue.isEmpty()) {
            Node curr = useLifo ? stack.pop() : queue.poll();
            if (curr.bound <= maxProfit || curr.level == n) {
                continue;
            }

            Item item = items[curr.level];

            // Include item
            int nextWeight = curr.weight + item.weight;
            if (nextWeight <= capacity) {
                List<Integer> includedList = new ArrayList<>(curr.items);
                includedList.add(item.id);
                Node includeNode = new Node(curr.level + 1, curr.profit + item.value, nextWeight, includedList);
                if (includeNode.profit > maxProfit) {
                    maxProfit = includeNode.profit;
                    bestItems = includedList;
                }
                includeNode.bound = computeUpperBound(includeNode, n, capacity, items);
                if (includeNode.bound > maxProfit) {
                    if (useLifo) {
                        stack.push(includeNode);
                    } else {
                        queue.add(includeNode);
                    }
                }
            }

            // Exclude item
            Node excludeNode = new Node(curr.level + 1, curr.profit, curr.weight, new ArrayList<>(curr.items));
            excludeNode.bound = computeUpperBound(excludeNode, n, capacity, items);
            if (excludeNode.bound > maxProfit) {
                if (useLifo) {
                    stack.push(excludeNode);
                } else {
                    queue.add(excludeNode);
                }
            }
        }

        System.out.println((useLifo ? "LIFO-BB" : "FIFO-BB") + " 0-1 Knapsack:");
        System.out.println("  Max profit   : " + maxProfit);
        System.out.println("  Item IDs used: " + bestItems);
    }

    public static void main(String[] args) {
        Item[] items = {
                new Item(1, 2, 40),
                new Item(2, 3, 50),
                new Item(3, 4, 100),
                new Item(4, 5, 95)
        };
        int capacity = 7;

        // Sort descending by value/weight ratio for tight fractional upper bounds
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        solve(items, capacity, true);  // LIFO Branch & Bound
        solve(items, capacity, false); // FIFO Branch & Bound
    }
}
