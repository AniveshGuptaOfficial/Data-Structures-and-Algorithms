public class HashFunctions {
    // 1. Division Method: h(k) = k mod m
    public static int divisionHash(int key, int tableSize) {
        return Math.floorMod(key, tableSize);
    }

    // 2. Multiplication Method: h(k) = floor(m * ((k * A) mod 1))
    public static int multiplicationHash(int key, int tableSize) {
        double a = (Math.sqrt(5) - 1) / 2.0; // Knuth's constant (~0.6180339887)
        double frac = (Math.abs((double) key) * a) % 1.0;
        return (int) Math.floor(tableSize * frac);
    }

    // 3. Mid-Square Method: square key and extract middle digits mod tableSize
    public static int midSquareHash(int key, int tableSize) {
        long sq = (long) key * key;
        String digits = Long.toString(sq);
        int mid = digits.length() / 2;
        int start = Math.max(0, mid - 1);
        int end = Math.min(digits.length(), start + 2);
        int middleVal = Integer.parseInt(digits.substring(start, end));
        return Math.floorMod(middleVal, tableSize);
    }

    // 4. Folding Method (shift folding in chunks of 2 digits)
    public static int foldingHash(int key, int tableSize) {
        int val = Math.abs(key);
        int sum = 0;
        while (val > 0) {
            sum += val % 100;
            val /= 100;
        }
        return Math.floorMod(sum, tableSize);
    }

    public static void main(String[] args) {
        int tableSize = 11;
        int[] keys = { 1234, 5678, 91011, 42, 73 };

        System.out.println("Table size: " + tableSize);
        System.out.printf("%-10s %-10s %-15s %-12s %-10s%n",
                "Key", "Division", "Multiplication", "Mid-Square", "Folding");
        for (int key : keys) {
            System.out.printf("%-10d %-10d %-15d %-12d %-10d%n",
                    key,
                    divisionHash(key, tableSize),
                    multiplicationHash(key, tableSize),
                    midSquareHash(key, tableSize),
                    foldingHash(key, tableSize));
        }
    }
}
