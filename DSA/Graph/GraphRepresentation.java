import java.util.ArrayList;
import java.util.List;

public class GraphRepresentation {
    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private final int vertices;
    private final List<List<Edge>> adjList;
    private final int[][] adjMatrix;
    private final boolean directed;

    public GraphRepresentation(int vertices, boolean directed) {
        this.vertices = vertices;
        this.directed = directed;
        this.adjList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
        this.adjMatrix = new int[vertices][vertices];
    }

    public void addEdge(int u, int v) {
        addEdge(u, v, 1);
    }

    public void addEdge(int u, int v, int weight) {
        adjList.get(u).add(new Edge(v, weight));
        adjMatrix[u][v] = weight;
        if (!directed) {
            adjList.get(v).add(new Edge(u, weight));
            adjMatrix[v][u] = weight;
        }
    }

    public void printAdjacencyList() {
        System.out.println("Adjacency List:");
        for (int u = 0; u < vertices; u++) {
            System.out.print("  " + u + " -> ");
            List<Edge> neighbors = adjList.get(u);
            for (int i = 0; i < neighbors.size(); i++) {
                Edge e = neighbors.get(i);
                System.out.print("(" + e.to + ", w=" + e.weight + ")");
                if (i < neighbors.size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println();
        }
    }

    public void printAdjacencyMatrix() {
        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < vertices; i++) {
            System.out.print("  ");
            for (int j = 0; j < vertices; j++) {
                System.out.printf("%3d ", adjMatrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        GraphRepresentation graph = new GraphRepresentation(5, false);
        graph.addEdge(0, 1, 2);
        graph.addEdge(0, 3, 6);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 3, 8);
        graph.addEdge(1, 4, 5);
        graph.addEdge(2, 4, 7);

        graph.printAdjacencyList();
        System.out.println();
        graph.printAdjacencyMatrix();
    }
}
