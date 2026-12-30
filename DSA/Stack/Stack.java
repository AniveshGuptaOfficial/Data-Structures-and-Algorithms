public class Stack {
    static final int MAX = 10;

    static class ArrayStack {
        int[] items = new int[MAX];
        int top = -1;
        int count = 0;

        boolean isFull() {
            return top == MAX - 1;
        }

        boolean isEmpty() {
            return top == -1;
        }

        void push(int newItem) {
            if (isFull()) {
                System.out.println("STACK FULL");
            } else {
                top++;
                items[top] = newItem;
                count++;
            }
        }

        void printStack() {
            System.out.print("Stack: ");
            for (int i = 0; i < count; i++) {
                System.out.print(items[i] + " ");
            }
            System.out.println();
        }

        void pop() {
            if (isEmpty()) {
                System.out.println("\n STACK EMPTY \n");
            } else {
                System.out.println("Item popped= " + items[top]);
                top--;
                count--;
            }
        }
    }

    public static void main(String[] args) {
        ArrayStack s = new ArrayStack();

        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        s.printStack();

        s.pop();
        System.out.println("\nAfter popping out");

        s.printStack();
    }
}
