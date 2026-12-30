public class Deque {
    private final int[] arr;
    private final int capacity;
    private int front;
    private int rear;
    private int size;

    public Deque(int capacity) {
        this.capacity = capacity;
        this.arr = new int[capacity];
        this.front = -1;
        this.rear = 0;
        this.size = 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void insertFront(int key) {
        if (isFull()) {
            System.out.println("Deque Overflow (cannot insert " + key + " at front)");
            return;
        }
        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            front = (front - 1 + capacity) % capacity;
        }
        arr[front] = key;
        size++;
    }

    public void insertRear(int key) {
        if (isFull()) {
            System.out.println("Deque Overflow (cannot insert " + key + " at rear)");
            return;
        }
        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }
        arr[rear] = key;
        size++;
    }

    public int deleteFront() {
        if (isEmpty()) {
            System.out.println("Deque Underflow");
            return Integer.MIN_VALUE;
        }
        int val = arr[front];
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        size--;
        return val;
    }

    public int deleteRear() {
        if (isEmpty()) {
            System.out.println("Deque Underflow");
            return Integer.MIN_VALUE;
        }
        int val = arr[rear];
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            rear = (rear - 1 + capacity) % capacity;
        }
        size--;
        return val;
    }

    public int getFront() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return Integer.MIN_VALUE;
        }
        return arr[front];
    }

    public int getRear() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return Integer.MIN_VALUE;
        }
        return arr[rear];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Deque: []");
            return;
        }
        System.out.print("Deque: [");
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % capacity;
            System.out.print(arr[idx]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        Deque dq = new Deque(5);
        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertFront(5);
        dq.insertFront(2);
        dq.insertRear(30);
        dq.display();
        dq.insertRear(40); // overflow test

        System.out.println("Front: " + dq.getFront() + ", Rear: " + dq.getRear());
        System.out.println("Deleted front: " + dq.deleteFront());
        System.out.println("Deleted rear : " + dq.deleteRear());
        dq.display();
    }
}
