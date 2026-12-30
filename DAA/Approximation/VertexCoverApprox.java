import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class VertexCoverApprox {
    static class Edge {
        int u;
        int v;

        Edge(int u, int v) {
            this.u = u;
            this.v = v;
        }
    }

    // Standard 2-Approximation algorithm: repeatedly pick an uncovered edge and add both endpoints
    static Set<Integer> findApproxVertexCover(int vertices, List<Edge> edges) {
        boolean[] covered = new boolean[vertices];
        Set<Integer> cover = new LinkedHashSet<>();

        for (Edge edge : edges) {
            if (!covered[edge.u] && !covered[edge.v]) {
                covered[edge.u] = true;
                covered[edge.v] = true;
                cover.add(edge.u);
                cover.add(edge.v);
            }
        }
        return cover;
    }

    public static void main(String[] args) {
        int vertices = 7;
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1));
        edges.add(new Edge(0, 2));
        edges.add(new Edge(1, 3));
        edges.add(new Edge(3, 4));
        edges.add(new Edge(4, 5));
        edges.add(new Edge(5, 6));

        Set<Integer> cover = findApproxVertexCover(vertices, edges);
        System.out.println("Approximate Vertex Cover (2-approx): " + cover);
        System.out.println("Cover size: " + cover.size());
    }
}
