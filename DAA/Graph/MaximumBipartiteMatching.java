import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class MaximumBipartiteMatching {
    static boolean bfs(int[][] residual, int source, int sink, int[] parent) {
        int total = residual.length;
        boolean[] visited = new boolean[total];
        Arrays.fill(parent, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        visited[source] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v = 0; v < total; v++) {
                if (!visited[v] && residual[u][v] > 0) {
                    visited[v] = true;
                    parent[v] = u;
                    if (v == sink) {
                        return true;
                    }
                    queue.add(v);
                }
            }
        }
        return false;
    }

    static void solveMatching(boolean[][] bipartite, int leftCount, int rightCount) {
        int source = 0;
        int leftOffset = 1;
        int rightOffset = 1 + leftCount;
        int sink = 1 + leftCount + rightCount;
        int total = sink + 1;

        int[][] residual = new int[total][total];

        // Source -> Left vertices
        for (int u = 0; u < leftCount; u++) {
            residual[source][leftOffset + u] = 1;
        }
        // Left -> Right edges
        for (int u = 0; u < leftCount; u++) {
            for (int v = 0; v < rightCount; v++) {
                if (bipartite[u][v]) {
                    residual[leftOffset + u][rightOffset + v] = 1;
                }
            }
        }
        // Right vertices -> Sink
        for (int v = 0; v < rightCount; v++) {
            residual[rightOffset + v][sink] = 1;
        }

        int[] parent = new int[total];
        int maxMatching = 0;
        while (bfs(residual, source, sink, parent)) {
            int pathFlow = Integer.MAX_VALUE;
            for (int cur = sink; cur != source; cur = parent[cur]) {
                pathFlow = Math.min(pathFlow, residual[parent[cur]][cur]);
            }
            for (int cur = sink; cur != source; cur = parent[cur]) {
                int prev = parent[cur];
                residual[prev][cur] -= pathFlow;
                residual[cur][prev] += pathFlow;
            }
            maxMatching += pathFlow;
        }

        System.out.println("Maximum Bipartite Matching Size: " + maxMatching);
        System.out.println("Matched pairs (Applicant -> Job):");
        for (int u = 0; u < leftCount; u++) {
            for (int v = 0; v < rightCount; v++) {
                if (bipartite[u][v] && residual[leftOffset + u][rightOffset + v] == 0) {
                    System.out.println("  Applicant " + u + " -> Job " + v);
                }
            }
        }
    }

    public static void main(String[] args) {
        boolean[][] bipartite = {
                { false, true, true, false, false, false },
                { true, false, false, true, false, false },
                { false, false, true, false, false, false },
                { false, false, true, true, false, false },
                { false, false, false, false, false, false },
                { false, false, false, false, false, true }
        };
        solveMatching(bipartite, 6, 6);
    }
}
