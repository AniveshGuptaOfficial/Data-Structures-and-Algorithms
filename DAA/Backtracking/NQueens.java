import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NQueens {
    static void addSolution(List<int[][]> solutions, int[][] board, int n) {
        int[][] copy = new int[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(board[i], 0, copy[i], 0, n);
        }
        solutions.add(copy);
    }

    static boolean isSafe(int row, int col, int[][] board, int n) {
        int x = row;
        int y = col;
        while (y >= 0) {
            if (board[x][y] == 1) {
                return false;
            }
            y--;
        }

        x = row;
        y = col;
        while (x >= 0 && y >= 0) {
            if (board[x][y] == 1) {
                return false;
            }
            x--;
            y--;
        }

        x = row;
        y = col;
        while (x < n && y >= 0) {
            if (board[x][y] == 1) {
                return false;
            }
            x++;
            y--;
        }

        return true;
    }

    static void solve(int col, List<int[][]> solutions, int[][] board, int n) {
        if (col == n) {
            addSolution(solutions, board, n);
            return;
        }

        for (int row = 0; row < n; row++) {
            if (isSafe(row, col, board, n)) {
                board[row][col] = 1;
                solve(col + 1, solutions, board, n);
                board[row][col] = 0;
            }
        }
    }

    static void printSolutions(List<int[][]> solutions, int n) {
        for (int k = 0; k < solutions.size(); k++) {
            int[][] board = solutions.get(k);
            System.out.println("Solution " + (k + 1) + ":");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print((board[i][j] == 1 ? 'Q' : '.') + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of N: ");
        int n = scanner.nextInt();
        int[][] board = new int[n][n];
        List<int[][]> solutions = new ArrayList<>();

        solve(0, solutions, board, n);

        if (solutions.isEmpty()) {
            System.out.println("No solutions exist for N = " + n + ".");
        } else {
            System.out.println("Total solutions for N = " + n + ": " + solutions.size() + "\n");
            printSolutions(solutions, n);
        }

        scanner.close();
    }
}
