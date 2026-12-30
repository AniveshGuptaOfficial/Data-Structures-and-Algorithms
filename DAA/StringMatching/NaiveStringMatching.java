public class NaiveStringMatching {
    static void search(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        boolean found = false;

        if (m == 0 || m > n) {
            System.out.println("Pattern not found.");
            return;
        }

        for (int shift = 0; shift <= n - m; shift++) {
            int j = 0;
            while (j < m && text.charAt(shift + j) == pattern.charAt(j)) {
                j++;
            }
            if (j == m) {
                System.out.println("Pattern found at shift " + shift);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Pattern not found.");
        }
    }

    public static void main(String[] args) {
        String text = "AABAACAADAABAABA";
        String pattern = "AABA";
        System.out.println("Text   : " + text);
        System.out.println("Pattern: " + pattern);
        search(text, pattern);
    }
}
