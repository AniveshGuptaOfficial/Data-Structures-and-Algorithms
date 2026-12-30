import java.util.Scanner;

public class RabinKarp {
    static final int D = 256;
    static final int Q = 101;

    static void rabinKarpSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        int p = 0;
        int t = 0;
        int h = 1;
        boolean found = false;

        if (m == 0 || m > n) {
            System.out.println("Pattern not found");
            return;
        }

        for (int i = 0; i < m - 1; i++) {
            h = (h * D) % Q;
        }

        for (int i = 0; i < m; i++) {
            p = (D * p + pattern.charAt(i)) % Q;
            t = (D * t + text.charAt(i)) % Q;
        }

        for (int i = 0; i <= n - m; i++) {
            if (p == t) {
                int j;
                for (j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        break;
                    }
                }
                if (j == m) {
                    System.out.println("Pattern found at shift " + i);
                    found = true;
                }
            }
            if (i < n - m) {
                t = (D * (t - text.charAt(i) * h) + text.charAt(i + m)) % Q;
                if (t < 0) {
                    t += Q;
                }
            }
        }

        if (!found) {
            System.out.println("Pattern not found");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = scanner.next();
        System.out.print("Enter the pattern: ");
        String pattern = scanner.next();

        rabinKarpSearch(text, pattern);
        scanner.close();
    }
}
