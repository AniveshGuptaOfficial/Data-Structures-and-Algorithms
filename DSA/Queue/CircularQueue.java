public class CircularQueue {
    static final int N = 5;
    static int[] queue = new int[N];
    static int front = -1;
    static int rear = -1;

    static void enqueue(int x) {
        if (((rear + 1) % N) == front) {
            System.out.println("\nQueue is full");
        } else if (front == -1 && rear == -1) {
            front = rear = 0;
            queue[rear] = x;
        } else {
            rear = (rear + 1) % N;
            queue[rear] = x;
        }
    }

    static void display() {
        if (front == -1 && rear == -1) {
            System.out.println("\nQueue is empty");
        } else {
            System.out.println("Queue elements: ");
            int i = front;
            while (i != rear) {
                System.out.print(queue[i] + " ");
                i = (i + 1) % N;
            }
            System.out.print(queue[i]);
        }
    }

    static void dequeue() {
        if (front == -1 && rear == -1) {
            System.out.println("Queue is empty");
        } else if (front == rear) {
            System.out.println("Dequeued " + queue[front]);
            front = rear = -1;
        } else {
            System.out.print("\nDequeued " + queue[front]);
            front = (front + 1) % N;
        }
    }

    static void peek() {
        if (front == -1 && rear == -1) {
            System.out.println("\nQueue Empty");
        } else {
            System.out.println("\n" + queue[front] + " ");
        }
    }

    public static void main(String[] args) {
        enqueue(2);
        enqueue(-1);
        enqueue(5);
        enqueue(6);
        enqueue(7);
        display();
        dequeue();
        dequeue();
        enqueue(0);
        enqueue(10);
        enqueue(11);
        display();
        peek();
    }
}
