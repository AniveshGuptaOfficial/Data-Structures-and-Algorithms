public class StackUsingLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head = null;

    static void push(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    static void pop() {
        if (head == null) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Popped element = " + head.data);
            head = head.next;
        }
    }

    static void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        System.out.println("Linked List");
        printList();
        pop();
        System.out.println("After the pop, the new linked list");
        printList();
        pop();
        System.out.println("After the pop, the new linked list");
        printList();
    }
}
