import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ExtendibleHashing {
    static class Bucket {
        int localDepth;
        final int capacity;
        final List<Integer> values = new ArrayList<>();

        Bucket(int localDepth, int capacity) {
            this.localDepth = localDepth;
            this.capacity = capacity;
        }

        boolean isFull() {
            return values.size() >= capacity;
        }
    }

    private int globalDepth;
    private final int bucketCapacity;
    private final List<Bucket> directory;

    public ExtendibleHashing(int bucketCapacity) {
        this.globalDepth = 1;
        this.bucketCapacity = bucketCapacity;
        this.directory = new ArrayList<>();
        directory.add(new Bucket(1, bucketCapacity));
        directory.add(new Bucket(1, bucketCapacity));
    }

    private int hashIndex(int key) {
        int mask = (1 << globalDepth) - 1;
        return key & mask;
    }

    private void doubleDirectory() {
        int oldSize = directory.size();
        for (int i = 0; i < oldSize; i++) {
            directory.add(directory.get(i));
        }
        globalDepth++;
    }

    private void splitBucket(int index) {
        Bucket oldBucket = directory.get(index);
        if (oldBucket.localDepth == globalDepth) {
            doubleDirectory();
        }

        int newLocalDepth = oldBucket.localDepth + 1;
        Bucket newBucket = new Bucket(newLocalDepth, bucketCapacity);
        oldBucket.localDepth = newLocalDepth;

        int highBit = 1 << (newLocalDepth - 1);
        for (int i = 0; i < directory.size(); i++) {
            if (directory.get(i) == oldBucket && (i & highBit) != 0) {
                directory.set(i, newBucket);
            }
        }

        List<Integer> existing = new ArrayList<>(oldBucket.values);
        oldBucket.values.clear();
        for (int val : existing) {
            directory.get(hashIndex(val)).values.add(val);
        }
    }

    public void insert(int key) {
        if (search(key)) {
            return;
        }
        while (true) {
            int idx = hashIndex(key);
            Bucket bucket = directory.get(idx);
            if (!bucket.isFull()) {
                bucket.values.add(key);
                return;
            }
            splitBucket(idx);
        }
    }

    public boolean search(int key) {
        return directory.get(hashIndex(key)).values.contains(key);
    }

    public void display() {
        System.out.println("Extendible Hash Table (globalDepth=" + globalDepth + "):");
        Set<Bucket> printed = new HashSet<>();
        for (int i = 0; i < directory.size(); i++) {
            Bucket b = directory.get(i);
            String bin = String.format("%" + globalDepth + "s", Integer.toBinaryString(i)).replace(' ', '0');
            if (printed.add(b)) {
                System.out.println("  [" + bin + "] -> Bucket(ld=" + b.localDepth + ") " + b.values);
            } else {
                System.out.println("  [" + bin + "] -> (shared bucket, ld=" + b.localDepth + ")");
            }
        }
    }

    public static void main(String[] args) {
        ExtendibleHashing eh = new ExtendibleHashing(2);
        int[] keys = { 16, 4, 6, 22, 24, 10, 31, 7, 9, 20 };
        for (int key : keys) {
            eh.insert(key);
        }
        eh.display();
        System.out.println("Search 22: " + eh.search(22));
        System.out.println("Search 15: " + eh.search(15));
    }
}
