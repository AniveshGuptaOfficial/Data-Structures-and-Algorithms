import java.util.Arrays;

public class GraphColoring {
    static boolean isSafe(int vertex, int[][] graph, int[] colors, int color) {
        for (int i = 0; i < graph.length; i++) {
            if (graph[vertex][i] == 1 && colors[i] == color) {
                return false;
            }
        }
        return true;
    }

    static boolean colorGraph(int vertex, int[][] graph, int[] colors, int maxColors) {
        if (vertex == graph.length) {
            return true;
        }
        for (int c = 1; c <= maxColors; c++) {
            if (isSafe(vertex, graph, colors, c)) {
                colors[vertex] = c;
                if (colorGraph(vertex + 1, graph, colors, maxColors)) {
                    return true;
                }
                colors[vertex] = 0; // backtrack
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] graph = {
                { 0, 1, 1, 1 },
                { 1, 0, 1, 0 },
                { 1, 1, 0, 1 },
                { 1, 0, 1, 0 }
        };
        int maxColors = 3;
        int[] colors = new int[graph.length];

        if (colorGraph(0, graph, colors, maxColors)) {
            System.out.println("Solution exists with " + maxColors + " colors:");
            System.out.println("Vertex colors: " + Arrays.toString(colors));
        } else {
            System.out.println("No valid coloring exists with " + maxColors + " colors.");
        }
    }
}
