import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TravellingSalesmanDP {
    static final int INF = 1_000_000_000;

    static void solveTSP(int[][] dist) {
        int n = dist.length;
        int fullMask = (1 << n) - 1;
        int[][] dp = new int[1 << n][n];
        int[][] parent = new int[1 << n][n];

        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }
        for (int[] row : parent) {
            Arrays.fill(row, -1);
        }

        dp[1][0] = 0; // start at city 0

        for (int mask = 1; mask <= fullMask; mask++) {
            if ((mask & 1) == 0) {
                continue;
            }
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[mask][u] == INF) {
                    continue;
                }
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0 || dist[u][v] >= INF) {
                        continue;
                    }
                    int nextMask = mask | (1 << v);
                    int candidate = dp[mask][u] + dist[u][v];
                    if (candidate < dp[nextMask][v]) {
                        dp[nextMask][v] = candidate;
                        parent[nextMask][v] = u;
                    }
                }
            }
        }

        int minCost = INF;
        int lastCity = -1;
        for (int u = 1; u < n; u++) {
            if (dp[fullMask][u] < INF && dist[u][0] < INF) {
                int cost = dp[fullMask][u] + dist[u][0];
                if (cost < minCost) {
                    minCost = cost;
                    lastCity = u;
                }
            }
        }

        List<Integer> tour = new ArrayList<>();
        int mask = fullMask;
        int curr = lastCity;
        while (curr != -1) {
            tour.add(0, curr);
            int prev = parent[mask][curr];
            mask ^= (1 << curr);
            curr = prev;
        }
        tour.add(0);

        System.out.println("Minimum TSP Tour Cost: " + minCost);
        System.out.println("Optimal Tour: " + tour);
    }

    public static void main(String[] args) {
        int[][] dist = {
                { 0, 10, 15, 20 },
                { 10, 0, 35, 25 },
                { 15, 35, 0, 30 },
                { 20, 25, 30, 0 }
        };
        solveTSP(dist);
    }
}
