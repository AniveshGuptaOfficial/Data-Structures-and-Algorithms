import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class FordFulkerson {
    static class Graph {
        int vertices;
        int[][] capacity;

        Graph(int vertices) {
            this.vertices = vertices;
            this.capacity = new int[vertices][vertices];
        }

        void addEdge(int u, int v, int cap) {
            capacity[u][v] = cap;
        }
    }

    static boolean bfs(Graph graph, int s, int t, int[] parent) {
        int vCount = graph.vertices;
        boolean[] visited = new boolean[vCount];
        Queue<Integer> queue = new ArrayDeque<>();

        queue.add(s);
        visited[s] = true;
        parent[s] = -1;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v = 0; v < vCount; v++) {
                if (!visited[v] && graph.capacity[u][v] > 0) {
                    parent[v] = u;
                    visited[v] = true;
                    queue.add(v);
                    if (v == t) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static int fordFulkerson(Graph graph, int s, int t) {
        int vCount = graph.vertices;
        Graph residualGraph = new Graph(vCount);
        for (int u = 0; u < vCount; u++) {
            System.arraycopy(graph.capacity[u], 0, residualGraph.capacity[u], 0, vCount);
        }

        int[] parent = new int[vCount];
        int maxFlow = 0;

        while (bfs(residualGraph, s, t, parent)) {
            int pathFlow = Integer.MAX_VALUE;
            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                pathFlow = Math.min(pathFlow, residualGraph.capacity[u][v]);
            }

            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                residualGraph.capacity[u][v] -= pathFlow;
                residualGraph.capacity[v][u] += pathFlow;
            }

            maxFlow += pathFlow;
        }

        return maxFlow;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = scanner.nextInt();
        Graph graph = new Graph(v);

        System.out.print("Enter number of edges: ");
        int e = scanner.nextInt();
        System.out.println("Enter edges (source destination capacity):");
        for (int i = 0; i < e; i++) {
            int u = scanner.nextInt();
            int dest = scanner.nextInt();
            int cap = scanner.nextInt();
            graph.addEdge(u, dest, cap);
        }

        System.out.print("Enter source node: ");
        int s = scanner.nextInt();
        System.out.print("Enter sink node: ");
        int t = scanner.nextInt();

        System.out.println("The maximum possible flow is " + fordFulkerson(graph, s, t));
        scanner.close();
    }
}
