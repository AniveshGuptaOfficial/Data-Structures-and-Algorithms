public class LinearQueue {
    static class Queue {
        int front;
        int rear;
        int size;
        int capacity;
        int[] array;

        Queue(int capacity) {
            this.capacity = capacity;
            this.front = 0;
            this.size = 0;
            this.rear = capacity - 1;
            this.array = new int[capacity];
        }

        boolean isFull() {
            return size == capacity;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void enqueue(int item) {
            if (isFull()) {
                return;
            }
            rear = (rear + 1) % capacity;
            array[rear] = item;
            size++;
            System.out.println(item + " enqueued to queue");
        }

        int dequeue() {
            if (isEmpty()) {
                return Integer.MIN_VALUE;
            }
            int item = array[front];
            front = (front + 1) % capacity;
            size--;
            return item;
        }

        int getFront() {
            if (isEmpty()) {
                return Integer.MIN_VALUE;
            }
            return array[front];
        }

        int getRear() {
            if (isEmpty()) {
                return Integer.MIN_VALUE;
            }
            return array[rear];
        }
    }

    public static void main(String[] args) {
        Queue queue = new Queue(1000);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        System.out.println(queue.dequeue() + " dequeued from queue\n");

        System.out.println("Front item is " + queue.getFront());
        System.out.println("Rear item is " + queue.getRear());
    }
}
