import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SeparateChainingHashTable {
    private final int capacity;
    private final List<LinkedList<Integer>> table;

    public SeparateChainingHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            table.add(new LinkedList<>());
        }
    }

    private int hash(int key) {
        return Math.floorMod(key, capacity);
    }

    public void insert(int key) {
        LinkedList<Integer> bucket = table.get(hash(key));
        if (!bucket.contains(key)) {
            bucket.add(key);
        }
    }

    public boolean search(int key) {
        return table.get(hash(key)).contains(key);
    }

    public boolean delete(int key) {
        return table.get(hash(key)).remove(Integer.valueOf(key));
    }

    public void display() {
        System.out.println("Separate Chaining Hash Table:");
        for (int i = 0; i < capacity; i++) {
            System.out.println("  [" + i + "] -> " + table.get(i));
        }
    }

    public static void main(String[] args) {
        SeparateChainingHashTable ht = new SeparateChainingHashTable(7);
        int[] keys = { 15, 11, 27, 8, 12, 22, 29 };
        for (int key : keys) {
            ht.insert(key);
        }
        ht.display();

        System.out.println("Search 22: " + ht.search(22));
        ht.delete(12);
        System.out.println("After deleting 12:");
        ht.display();
    }
}
