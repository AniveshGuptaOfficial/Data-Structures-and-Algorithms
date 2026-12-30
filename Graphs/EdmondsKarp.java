import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class EdmondsKarp {
    static boolean bfs(int[][] residual, int source, int sink, int[] parent) {
        int v = residual.length;
        boolean[] visited = new boolean[v];
        Arrays.fill(parent, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        visited[source] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int next = 0; next < v; next++) {
                if (!visited[next] && residual[u][next] > 0) {
                    visited[next] = true;
                    parent[next] = u;
                    if (next == sink) {
                        return true;
                    }
                    queue.add(next);
                }
            }
        }
        return false;
    }

    static int maxFlow(int[][] capacity, int source, int sink) {
        int v = capacity.length;
        int[][] residual = new int[v][v];
        for (int i = 0; i < v; i++) {
            System.arraycopy(capacity[i], 0, residual[i], 0, v);
        }

        int[] parent = new int[v];
        int totalFlow = 0;

        while (bfs(residual, source, sink, parent)) {
            int pathFlow = Integer.MAX_VALUE;
            for (int cur = sink; cur != source; cur = parent[cur]) {
                int prev = parent[cur];
                pathFlow = Math.min(pathFlow, residual[prev][cur]);
            }
            for (int cur = sink; cur != source; cur = parent[cur]) {
                int prev = parent[cur];
                residual[prev][cur] -= pathFlow;
                residual[cur][prev] += pathFlow;
            }
            totalFlow += pathFlow;
        }

        return totalFlow;
    }

    public static void main(String[] args) {
        int[][] capacity = {
                { 0, 16, 13, 0, 0, 0 },
                { 0, 0, 10, 12, 0, 0 },
                { 0, 4, 0, 0, 14, 0 },
                { 0, 0, 9, 0, 0, 20 },
                { 0, 0, 0, 7, 0, 4 },
                { 0, 0, 0, 0, 0, 0 }
        };

        System.out.println("Edmonds-Karp Maximum Flow (0 -> 5): " + maxFlow(capacity, 0, 5));
    }
}
