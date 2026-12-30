import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class BFS {
    private final int vertices;
    private final List<List<Integer>> adj;

    public BFS(int vertices) {
        this.vertices = vertices;
        this.adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        int[] distance = new int[vertices];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        distance[start] = 0;
        queue.add(start);

        System.out.print("BFS from " + start + ": ");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : adj.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[current] + 1;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();

        System.out.println("Distances (edges) from " + start + ":");
        for (int i = 0; i < vertices; i++) {
            System.out.println("  Vertex " + i + ": " + (distance[i] == -1 ? "unreachable" : distance[i]));
        }
    }

    public static void main(String[] args) {
        BFS graph = new BFS(6);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);

        graph.bfs(0);
    }
}
