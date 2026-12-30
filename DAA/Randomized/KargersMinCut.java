import java.util.List;
import java.util.Random;

public class KargersMinCut {
    static class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    static class DisjointSet {
        int[] parent;
        int[] rank;

        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    static int singleContractionCut(int vertices, List<Edge> edges, Random rand) {
        DisjointSet dsu = new DisjointSet(vertices);
        int remainingVertices = vertices;

        while (remainingVertices > 2) {
            Edge e = edges.get(rand.nextInt(edges.size()));
            int setU = dsu.find(e.src);
            int setV = dsu.find(e.dest);
            if (setU == setV) {
                continue;
            }
            dsu.union(setU, setV);
            remainingVertices--;
        }

        int cutEdges = 0;
        for (Edge e : edges) {
            if (dsu.find(e.src) != dsu.find(e.dest)) {
                cutEdges++;
            }
        }
        return cutEdges;
    }

    public static void main(String[] args) {
        int vertices = 4;
        List<Edge> edges = List.of(
                new Edge(0, 1),
                new Edge(0, 2),
                new Edge(0, 3),
                new Edge(1, 3),
                new Edge(2, 3)
        );

        Random rand = new Random(42);
        int trials = 100;
        int minCut = Integer.MAX_VALUE;
        for (int t = 0; t < trials; t++) {
            minCut = Math.min(minCut, singleContractionCut(vertices, edges, rand));
        }

        System.out.println("Global Minimum Cut found by Karger's Algorithm (" + trials + " trials): " + minCut);
    }
}
