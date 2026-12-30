import java.util.Scanner;

public class FloydWarshall {
    static final int INF = 99999;

    static void floydWarshall(int[][] graph, int vertices) {
        int[][] dist = new int[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            System.arraycopy(graph[i], 0, dist[i], 0, vertices);
        }

        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        printSolution(dist, vertices);
    }

    static void printSolution(int[][] dist, int vertices) {
        System.out.println("All-pairs shortest distances:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (dist[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int vertices = scanner.nextInt();

        int[][] graph = new int[vertices][vertices];
        System.out.println("Enter the adjacency matrix (use " + INF + " for INF):");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                graph[i][j] = scanner.nextInt();
            }
        }

        floydWarshall(graph, vertices);
        scanner.close();
    }
}
