import java.util.Scanner;

public class KMP {
    static void computeLPSArray(String pattern, int m, int[] lps) {
        int len = 0;
        lps[0] = 0;
        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    static void kmpSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        if (m == 0) {
            System.out.println("Pattern is empty");
            return;
        }

        int[] lps = new int[m];
        computeLPSArray(pattern, m, lps);

        int i = 0;
        int j = 0;
        boolean found = false;
        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }
            if (j == m) {
                System.out.println("Pattern found at shift " + (i - j));
                j = lps[j - 1];
                found = true;
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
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

        kmpSearch(text, pattern);
        scanner.close();
    }
}
