import java.util.Arrays;
import java.util.Random;

public class OpenAddressingHashTable {
    enum ProbingMethod {
        LINEAR,
        QUADRATIC,
        DOUBLE_HASHING,
        RANDOM
    }

    private static final int EMPTY = Integer.MIN_VALUE;
    private static final int DELETED = Integer.MIN_VALUE + 1;

    private final int capacity;
    private final int[] table;
    private final ProbingMethod method;
    private final int[] randomOffsets;

    public OpenAddressingHashTable(int capacity, ProbingMethod method) {
        this.capacity = capacity;
        this.method = method;
        this.table = new int[capacity];
        Arrays.fill(table, EMPTY);
        this.randomOffsets = buildRandomPermutation(capacity);
    }

    private static int[] buildRandomPermutation(int size) {
        int[] perm = new int[size];
        for (int i = 0; i < size; i++) {
            perm[i] = i;
        }
        Random rand = new Random(42); // deterministic permutation for repeatable probing
        for (int i = size - 1; i > 0; i--) {
            int j = rand.nextInt(i) + 1; // keep perm[0] == 0
            int temp = perm[i];
            perm[i] = perm[j];
            perm[j] = temp;
        }
        return perm;
    }

    private int h1(int key) {
        return Math.floorMod(key, capacity);
    }

    private int h2(int key) {
        int prime = (capacity > 7) ? 7 : Math.max(1, capacity - 2);
        return prime - Math.floorMod(key, prime);
    }

    private int probeIndex(int key, int i) {
        int base = h1(key);
        return switch (method) {
            case LINEAR -> (base + i) % capacity;
            case QUADRATIC -> (base + i * i) % capacity;
            case DOUBLE_HASHING -> (base + i * h2(key)) % capacity;
            case RANDOM -> (base + randomOffsets[i]) % capacity;
        };
    }

    public boolean insert(int key) {
        int firstDeleted = -1;
        for (int i = 0; i < capacity; i++) {
            int idx = probeIndex(key, i);
            if (table[idx] == key) {
                return true;
            }
            if (table[idx] == DELETED && firstDeleted == -1) {
                firstDeleted = idx;
            }
            if (table[idx] == EMPTY) {
                table[firstDeleted != -1 ? firstDeleted : idx] = key;
                return true;
            }
        }
        if (firstDeleted != -1) {
            table[firstDeleted] = key;
            return true;
        }
        System.out.println("Table full! Could not insert " + key);
        return false;
    }

    public int search(int key) {
        for (int i = 0; i < capacity; i++) {
            int idx = probeIndex(key, i);
            if (table[idx] == EMPTY) {
                return -1;
            }
            if (table[idx] == key) {
                return idx;
            }
        }
        return -1;
    }

    public boolean delete(int key) {
        int idx = search(key);
        if (idx == -1) {
            return false;
        }
        table[idx] = DELETED;
        return true;
    }

    public void display() {
        System.out.print(method + ": [");
        for (int i = 0; i < capacity; i++) {
            if (table[i] == EMPTY) {
                System.out.print("_");
            } else if (table[i] == DELETED) {
                System.out.print("X");
            } else {
                System.out.print(table[i]);
            }
            if (i < capacity - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] keys = { 10, 22, 31, 4, 15, 28, 17, 88, 59 };

        for (ProbingMethod method : ProbingMethod.values()) {
            OpenAddressingHashTable ht = new OpenAddressingHashTable(11, method);
            for (int key : keys) {
                ht.insert(key);
            }
            ht.display();
            System.out.println("  search(28) -> index " + ht.search(28));
            ht.delete(22);
            System.out.println("  after delete(22), search(88) -> index " + ht.search(88));
            ht.display();
            System.out.println();
        }
    }
}
