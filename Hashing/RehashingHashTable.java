import java.util.Arrays;

public class RehashingHashTable {
    private static final int EMPTY = Integer.MIN_VALUE;
    private static final int DELETED = Integer.MIN_VALUE + 1;
    private static final double MAX_LOAD_FACTOR = 0.7;

    private int[] table;
    private int size;

    public RehashingHashTable(int initialCapacity) {
        this.table = new int[initialCapacity];
        Arrays.fill(this.table, EMPTY);
        this.size = 0;
    }

    private int hash(int key, int capacity) {
        return Math.floorMod(key, capacity);
    }

    private static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    private static int nextPrime(int n) {
        while (!isPrime(n)) {
            n++;
        }
        return n;
    }

    private void rehash() {
        int[] oldTable = table;
        int newCapacity = nextPrime(oldTable.length * 2);
        table = new int[newCapacity];
        Arrays.fill(table, EMPTY);
        size = 0;

        System.out.println("Rehashing: capacity " + oldTable.length + " -> " + newCapacity);
        for (int entry : oldTable) {
            if (entry != EMPTY && entry != DELETED) {
                insertInternal(entry);
            }
        }
    }

    private void insertInternal(int key) {
        int idx = hash(key, table.length);
        int firstDeleted = -1;

        for (int i = 0; i < table.length; i++) {
            int probe = (idx + i) % table.length;
            if (table[probe] == key) {
                return;
            }
            if (table[probe] == DELETED && firstDeleted == -1) {
                firstDeleted = probe;
            }
            if (table[probe] == EMPTY) {
                table[firstDeleted != -1 ? firstDeleted : probe] = key;
                size++;
                return;
            }
        }
        if (firstDeleted != -1) {
            table[firstDeleted] = key;
            size++;
        }
    }

    public void insert(int key) {
        if ((double) (size + 1) / table.length > MAX_LOAD_FACTOR) {
            rehash();
        }
        insertInternal(key);
    }

    public boolean search(int key) {
        int idx = hash(key, table.length);
        for (int i = 0; i < table.length; i++) {
            int probe = (idx + i) % table.length;
            if (table[probe] == EMPTY) {
                return false;
            }
            if (table[probe] == key) {
                return true;
            }
        }
        return false;
    }

    public void display() {
        System.out.printf("Table (size=%d, capacity=%d, load=%.2f): [",
                size, table.length, (double) size / table.length);
        for (int i = 0; i < table.length; i++) {
            System.out.print(table[i] == EMPTY ? "_" : table[i] == DELETED ? "X" : table[i]);
            if (i < table.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        RehashingHashTable ht = new RehashingHashTable(5);
        int[] keys = { 10, 20, 30, 40, 50, 60, 70, 80, 90 };
        for (int key : keys) {
            ht.insert(key);
            ht.display();
        }
        System.out.println("Search 50: " + ht.search(50));
        System.out.println("Search 99: " + ht.search(99));
    }
}
