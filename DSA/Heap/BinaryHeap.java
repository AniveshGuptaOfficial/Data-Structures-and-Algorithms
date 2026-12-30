import java.util.ArrayList;
import java.util.List;

public class BinaryHeap {
    private final List<Integer> heap = new ArrayList<>();
    private final boolean isMinHeap;

    public BinaryHeap(boolean isMinHeap) {
        this.isMinHeap = isMinHeap;
    }

    private boolean hasHigherPriority(int a, int b) {
        return isMinHeap ? a < b : a > b;
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    private void siftUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (hasHigherPriority(heap.get(idx), heap.get(parent))) {
                swap(idx, parent);
                idx = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int idx) {
        int size = heap.size();
        while (true) {
            int best = idx;
            int left = 2 * idx + 1;
            int right = 2 * idx + 2;

            if (left < size && hasHigherPriority(heap.get(left), heap.get(best))) {
                best = left;
            }
            if (right < size && hasHigherPriority(heap.get(right), heap.get(best))) {
                best = right;
            }
            if (best == idx) {
                break;
            }
            swap(idx, best);
            idx = best;
        }
    }

    public void buildHeap(int[] values) {
        heap.clear();
        for (int val : values) {
            heap.add(val);
        }
        for (int i = heap.size() / 2 - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    public void insert(int value) {
        heap.add(value);
        siftUp(heap.size() - 1);
    }

    public int peek() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap.get(0);
    }

    public int extract() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        int root = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return root;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void display() {
        System.out.println((isMinHeap ? "Min-Heap: " : "Max-Heap: ") + heap);
    }

    public static void main(String[] args) {
        int[] values = { 10, 4, 15, 20, 0, 8, 2 };

        BinaryHeap minHeap = new BinaryHeap(true);
        minHeap.buildHeap(values);
        minHeap.display();
        minHeap.insert(1);
        minHeap.display();
        System.out.println("Extract Min: " + minHeap.extract());
        minHeap.display();

        System.out.println();

        BinaryHeap maxHeap = new BinaryHeap(false);
        maxHeap.buildHeap(values);
        maxHeap.display();
        maxHeap.insert(25);
        maxHeap.display();
        System.out.println("Extract Max: " + maxHeap.extract());
        maxHeap.display();
    }
}
