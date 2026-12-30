public class AssemblyLineScheduling {
    static void schedule(int[][] stationTime, int[][] transferTime, int[] entryTime, int[] exitTime) {
        int n = stationTime[0].length;
        int[] f1 = new int[n];
        int[] f2 = new int[n];
        int[] l1 = new int[n];
        int[] l2 = new int[n];

        f1[0] = entryTime[0] + stationTime[0][0];
        f2[0] = entryTime[1] + stationTime[1][0];

        for (int j = 1; j < n; j++) {
            int stay1 = f1[j - 1] + stationTime[0][j];
            int switchTo1 = f2[j - 1] + transferTime[1][j] + stationTime[0][j];
            if (stay1 <= switchTo1) {
                f1[j] = stay1;
                l1[j] = 1;
            } else {
                f1[j] = switchTo1;
                l1[j] = 2;
            }

            int stay2 = f2[j - 1] + stationTime[1][j];
            int switchTo2 = f1[j - 1] + transferTime[0][j] + stationTime[1][j];
            if (stay2 <= switchTo2) {
                f2[j] = stay2;
                l2[j] = 2;
            } else {
                f2[j] = switchTo2;
                l2[j] = 1;
            }
        }

        int total1 = f1[n - 1] + exitTime[0];
        int total2 = f2[n - 1] + exitTime[1];
        int minTime;
        int lastLine;
        if (total1 <= total2) {
            minTime = total1;
            lastLine = 1;
        } else {
            minTime = total2;
            lastLine = 2;
        }

        int[] path = new int[n];
        path[n - 1] = lastLine;
        for (int j = n - 1; j > 0; j--) {
            path[j - 1] = (path[j] == 1) ? l1[j] : l2[j];
        }

        System.out.println("Minimum assembly time: " + minTime);
        System.out.println("Optimal station path:");
        for (int j = 0; j < n; j++) {
            System.out.println("  Station " + (j + 1) + " -> Line " + path[j]);
        }
    }

    public static void main(String[] args) {
        int[][] stationTime = {
                { 4, 5, 3, 2 },
                { 2, 10, 1, 4 }
        };
        int[][] transferTime = {
                { 0, 7, 4, 5 },
                { 0, 9, 2, 8 }
        };
        int[] entryTime = { 10, 12 };
        int[] exitTime = { 18, 7 };

        schedule(stationTime, transferTime, entryTime, exitTime);
    }
}
