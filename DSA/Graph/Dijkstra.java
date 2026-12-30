import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class State {
        int node;
        int dist;

        State(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }
    }

    static void dijkstra(int vertices, List<List<Edge>> adj, int source) {
        int[] dist = new int[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[source] = 0;
        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.dist));
        pq.add(new State(source, 0));

        while (!pq.isEmpty()) {
            State current = pq.poll();
            int u = current.node;
            if (current.dist > dist[u]) {
                continue;
            }
            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                int newDist = dist[u] + edge.weight;
                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    parent[v] = u;
                    pq.add(new State(v, newDist));
                }
            }
        }

        System.out.println("Dijkstra's Shortest Paths from Source " + source + ":");
        for (int v = 0; v < vertices; v++) {
            if (dist[v] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + v + ": INF (unreachable)");
            } else {
                List<Integer> path = new ArrayList<>();
                for (int curr = v; curr != -1; curr = parent[curr]) {
                    path.add(curr);
                }
                Collections.reverse(path);
                System.out.println("Vertex " + v + ": dist=" + dist[v] + ", path=" + path);
            }
        }
    }

    static void addUndirectedEdge(List<List<Edge>> adj, int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w));
    }

    public static void main(String[] args) {
        int vertices = 6;
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }

        addUndirectedEdge(adj, 0, 1, 4);
        addUndirectedEdge(adj, 0, 2, 1);
        addUndirectedEdge(adj, 2, 1, 2);
        addUndirectedEdge(adj, 1, 3, 1);
        addUndirectedEdge(adj, 2, 3, 5);
        addUndirectedEdge(adj, 3, 4, 3);
        addUndirectedEdge(adj, 4, 5, 2);

        dijkstra(vertices, adj, 0);
    }
}
