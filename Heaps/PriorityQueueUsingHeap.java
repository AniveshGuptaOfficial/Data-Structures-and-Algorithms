import java.util.ArrayList;
import java.util.List;

public class PriorityQueueUsingHeap {
    static class Item {
        String value;
        int priority;

        Item(String value, int priority) {
            this.value = value;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return "(" + value + ", p=" + priority + ")";
        }
    }

    private final List<Item> heap = new ArrayList<>();

    private void swap(int i, int j) {
        Item temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    private void siftUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (heap.get(idx).priority > heap.get(parent).priority) {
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
            int largest = idx;
            int left = 2 * idx + 1;
            int right = 2 * idx + 2;

            if (left < size && heap.get(left).priority > heap.get(largest).priority) {
                largest = left;
            }
            if (right < size && heap.get(right).priority > heap.get(largest).priority) {
                largest = right;
            }
            if (largest == idx) {
                break;
            }
            swap(idx, largest);
            idx = largest;
        }
    }

    public void enqueue(String value, int priority) {
        heap.add(new Item(value, priority));
        siftUp(heap.size() - 1);
    }

    public Item peek() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Priority Queue is empty");
        }
        return heap.get(0);
    }

    public Item dequeue() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Priority Queue is empty");
        }
        Item highest = heap.get(0);
        Item last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return highest;
    }

    public boolean changePriority(String value, int newPriority) {
        for (int i = 0; i < heap.size(); i++) {
            Item item = heap.get(i);
            if (item.value.equals(value)) {
                int oldPriority = item.priority;
                item.priority = newPriority;
                if (newPriority > oldPriority) {
                    siftUp(i);
                } else {
                    siftDown(i);
                }
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void display() {
        System.out.println("Priority Queue: " + heap);
    }

    public static void main(String[] args) {
        PriorityQueueUsingHeap pq = new PriorityQueueUsingHeap();
        pq.enqueue("Email", 2);
        pq.enqueue("System Crash", 10);
        pq.enqueue("Report", 5);
        pq.enqueue("Meeting", 7);

        pq.display();
        System.out.println("Peek highest priority: " + pq.peek());

        pq.changePriority("Email", 9);
        System.out.println("After raising Email priority to 9:");
        pq.display();

        System.out.println("Serving order:");
        while (!pq.isEmpty()) {
            System.out.println("  " + pq.dequeue());
        }
    }
}
