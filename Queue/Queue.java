public class Queue {
    static final int N = 5;
    static int[] queue = new int[N];
    static int front = -1;
    static int rear = -1;

    static void enqueue(int x) {
        if (rear == N - 1) {
            System.out.println("Queue Full");
        } else if (front == -1 && rear == -1) {
            front = rear = 0;
            queue[rear] = x;
        } else {
            rear++;
            queue[rear] = x;
        }
    }

    static void display() {
        if (front == -1 && rear == -1) {
            System.out.println("Queue Empty");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    static void peek() {
        if (front == -1 && rear == -1) {
            System.out.println("Queue Empty");
        } else {
            System.out.println(queue[front]);
        }
    }

    static void dequeue() {
        if (front == -1 && rear == -1) {
            System.out.println("Queue Empty");
        } else if (front == rear) {
            System.out.println("Dequeued " + queue[front]);
            front = rear = -1;
        } else {
            System.out.println("Dequeued " + queue[front]);
            front++;
        }
    }

    public static void main(String[] args) {
        enqueue(2);
        enqueue(5);
        enqueue(-1);
        display();
        peek();
        dequeue();
        peek();
        display();
    }
}
