public class PushRelabel {
    private final int vertices;
    private final int[][] capacity;
    private final int[][] flow;
    private final int[] height;
    private final int[] excess;

    public PushRelabel(int vertices) {
        this.vertices = vertices;
        this.capacity = new int[vertices][vertices];
        this.flow = new int[vertices][vertices];
        this.height = new int[vertices];
        this.excess = new int[vertices];
    }

    public void addEdge(int u, int v, int cap) {
        capacity[u][v] = cap;
    }

    private void push(int u, int v) {
        int delta = Math.min(excess[u], capacity[u][v] - flow[u][v]);
        flow[u][v] += delta;
        flow[v][u] -= delta;
        excess[u] -= delta;
        excess[v] += delta;
    }

    private void relabel(int u) {
        int minHeight = Integer.MAX_VALUE;
        for (int v = 0; v < vertices; v++) {
            if (capacity[u][v] - flow[u][v] > 0) {
                minHeight = Math.min(minHeight, height[v]);
            }
        }
        if (minHeight < Integer.MAX_VALUE) {
            height[u] = minHeight + 1;
        }
    }

    private int findOverflowVertex(int source, int sink) {
        for (int i = 0; i < vertices; i++) {
            if (i != source && i != sink && excess[i] > 0) {
                return i;
            }
        }
        return -1;
    }

    public int maxFlow(int source, int sink) {
        height[source] = vertices;
        for (int v = 0; v < vertices; v++) {
            if (capacity[source][v] > 0) {
                flow[source][v] = capacity[source][v];
                flow[v][source] = -capacity[source][v];
                excess[v] = capacity[source][v];
                excess[source] -= capacity[source][v];
            }
        }

        int u;
        while ((u = findOverflowVertex(source, sink)) != -1) {
            boolean pushed = false;
            for (int v = 0; v < vertices; v++) {
                if (capacity[u][v] - flow[u][v] > 0 && height[u] == height[v] + 1) {
                    push(u, v);
                    pushed = true;
                    break;
                }
            }
            if (!pushed) {
                relabel(u);
            }
        }

        return excess[sink];
    }

    public static void main(String[] args) {
        PushRelabel pr = new PushRelabel(6);
        pr.addEdge(0, 1, 16);
        pr.addEdge(0, 2, 13);
        pr.addEdge(1, 2, 10);
        pr.addEdge(2, 1, 4);
        pr.addEdge(1, 3, 12);
        pr.addEdge(3, 2, 9);
        pr.addEdge(2, 4, 14);
        pr.addEdge(4, 3, 7);
        pr.addEdge(3, 5, 20);
        pr.addEdge(4, 5, 4);

        System.out.println("Push-Relabel Maximum Flow (0 -> 5): " + pr.maxFlow(0, 5));
    }
}
