import java.util.Scanner;

public class MatrixChainMultiplication {
    static void printParenthesis(int i, int j, int[][] s, char[] name) {
        if (i == j) {
            System.out.print(name[0]++);
            return;
        }
        System.out.print("(");
        printParenthesis(i, s[i][j], s, name);
        printParenthesis(s[i][j] + 1, j, s, name);
        System.out.print(")");
    }

    static void matrixChainOrder(int[] p, int n) {
        int[][] m = new int[n][n];
        int[][] s = new int[n][n];

        for (int i = 1; i < n; i++) {
            m[i][i] = 0;
        }

        for (int l = 2; l < n; l++) {
            for (int i = 1; i < n - l + 1; i++) {
                int j = i + l - 1;
                m[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int q = m[i][k] + m[k + 1][j] + p[i - 1] * p[k] * p[j];
                    if (q < m[i][j]) {
                        m[i][j] = q;
                        s[i][j] = k;
                    }
                }
            }
        }

        System.out.println("\nMinimum number of multiplications: " + m[1][n - 1]);
        System.out.print("Optimal Parenthesization: ");
        char[] name = { 'A' };
        printParenthesis(1, n - 1, s, name);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of matrices: ");
        int n = scanner.nextInt();
        int[] p = new int[n + 1];

        System.out.print("Enter the dimensions: ");
        for (int i = 0; i <= n; i++) {
            p[i] = scanner.nextInt();
        }

        matrixChainOrder(p, n + 1);
        scanner.close();
    }
}
