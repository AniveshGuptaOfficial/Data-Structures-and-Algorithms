import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TSPApproximation {
    // 2-Approximation algorithm for Metric TSP using Prim's MST + Preorder Walk
    static List<List<Integer>> buildMST(int[][] graph) {
        int n = graph.length;
        int[] parent = new int[n];
        int[] key = new int[n];
        boolean[] inMST = new boolean[n];

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        key[0] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = -1;
            int minKey = Integer.MAX_VALUE;
            for (int v = 0; v < n; v++) {
                if (!inMST[v] && key[v] < minKey) {
                    minKey = key[v];
                    u = v;
                }
            }
            inMST[u] = true;
            for (int v = 0; v < n; v++) {
                if (graph[u][v] > 0 && !inMST[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        List<List<Integer>> tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        for (int v = 1; v < n; v++) {
            int u = parent[v];
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        return tree;
    }

    static void preorder(int node, List<List<Integer>> tree, boolean[] visited, List<Integer> tour) {
        visited[node] = true;
        tour.add(node);
        for (int neighbor : tree.get(node)) {
            if (!visited[neighbor]) {
                preorder(neighbor, tree, visited, tour);
            }
        }
    }

    static void approxTSP(int[][] graph) {
        List<List<Integer>> mst = buildMST(graph);
        boolean[] visited = new boolean[graph.length];
        List<Integer> tour = new ArrayList<>();

        preorder(0, mst, visited, tour);
        tour.add(0); // return to starting city

        int cost = 0;
        for (int i = 0; i < tour.size() - 1; i++) {
            cost += graph[tour.get(i)][tour.get(i + 1)];
        }

        System.out.println("Metric TSP Approximate Tour (2-approx): " + tour);
        System.out.println("Total Tour Cost: " + cost);
    }

    public static void main(String[] args) {
        int[][] graph = {
                { 0, 10, 15, 20 },
                { 10, 0, 35, 25 },
                { 15, 35, 0, 30 },
                { 20, 25, 30, 0 }
        };
        approxTSP(graph);
    }
}
