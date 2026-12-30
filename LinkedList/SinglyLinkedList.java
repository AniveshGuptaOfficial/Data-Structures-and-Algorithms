public class SinglyLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node insertAtBeginning(Node head, int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        return newNode;
    }

    static void insertAfter(Node prevNode, int newData) {
        if (prevNode == null) {
            System.out.print("the given previous node cannot be NULL");
            return;
        }
        Node newNode = new Node(newData);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
    }

    static Node insertAtEnd(Node head, int newData) {
        Node newNode = new Node(newData);
        if (head == null) {
            return newNode;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
        return head;
    }

    static Node deleteNode(Node head, int key) {
        Node temp = head;
        Node prev = null;

        if (temp != null && temp.data == key) {
            return temp.next;
        }

        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) {
            return head;
        }

        prev.next = temp.next;
        return head;
    }

    static boolean searchNode(Node head, int key) {
        Node current = head;
        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    static void sortLinkedList(Node head) {
        if (head == null) {
            return;
        }
        Node current = head;
        while (current != null) {
            Node index = current.next;
            while (index != null) {
                if (current.data > index.data) {
                    int temp = current.data;
                    current.data = index.data;
                    index.data = temp;
                }
                index = index.next;
            }
            current = current.next;
        }
    }

    static void printList(Node node) {
        while (node != null) {
            System.out.print(" " + node.data + " ");
            node = node.next;
        }
    }

    public static void main(String[] args) {
        Node head = null;
        head = insertAtEnd(head, 1);
        head = insertAtBeginning(head, 2);
        head = insertAtBeginning(head, 3);
        head = insertAtEnd(head, 4);
        insertAfter(head.next, 5);

        System.out.print("Linked list: ");
        printList(head);

        System.out.print("\nAfter deleting an element: ");
        head = deleteNode(head, 3);
        printList(head);

        int itemToFind = 3;
        if (searchNode(head, itemToFind)) {
            System.out.print("\n" + itemToFind + " is found");
        } else {
            System.out.print("\n" + itemToFind + " is not found");
        }

        sortLinkedList(head);
        System.out.print("\nSorted List: ");
        printList(head);
        System.out.println();
    }
}
