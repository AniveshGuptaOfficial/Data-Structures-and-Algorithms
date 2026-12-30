import java.util.Scanner;

public class LongestCommonSubsequence {
    static int[][] dp;
    static char[][] direction;
    static String seq1;
    static String seq2;

    static void printLCS(int i, int j) {
        if (i == 0 || j == 0) {
            return;
        }
        if (direction[i][j] == 'c') {
            printLCS(i - 1, j - 1);
            System.out.print(seq1.charAt(i - 1));
        } else if (direction[i][j] == 'u') {
            printLCS(i - 1, j);
        } else {
            printLCS(i, j - 1);
        }
    }

    static void computeLCS(int m, int n) {
        dp = new int[m + 1][n + 1];
        direction = new char[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (seq1.charAt(i - 1) == seq2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    direction[i][j] = 'c';
                } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                    dp[i][j] = dp[i - 1][j];
                    direction[i][j] = 'u';
                } else {
                    dp[i][j] = dp[i][j - 1];
                    direction[i][j] = 'l';
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the 1st sequence: ");
        seq1 = scanner.next();
        System.out.print("Enter the 2nd sequence: ");
        seq2 = scanner.next();

        int m = seq1.length();
        int n = seq2.length();
        computeLCS(m, n);

        System.out.print("\nThe Longest Common Subsequence is ");
        printLCS(m, n);
        System.out.println("\nLength of LCS: " + dp[m][n]);
        scanner.close();
    }
}
