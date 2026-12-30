public class DoublyLinkedList {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void insertAfter(int target, int data) {
        Node curr = head;
        while (curr != null && curr.data != target) {
            curr = curr.next;
        }
        if (curr == null) {
            System.out.println("Target " + target + " not found");
            return;
        }
        if (curr == tail) {
            insertAtEnd(data);
            return;
        }
        Node newNode = new Node(data);
        newNode.next = curr.next;
        newNode.prev = curr;
        curr.next.prev = newNode;
        curr.next = newNode;
    }

    public boolean delete(int key) {
        Node curr = head;
        while (curr != null && curr.data != key) {
            curr = curr.next;
        }
        if (curr == null) {
            return false;
        }
        if (curr == head) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
        } else if (curr == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            curr.prev.next = curr.next;
            curr.next.prev = curr.prev;
        }
        return true;
    }

    public boolean search(int key) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == key) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public void displayForward() {
        System.out.print("Forward : ");
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }
        System.out.println("NULL");
    }

    public void displayBackward() {
        System.out.print("Backward: ");
        Node curr = tail;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.prev;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertAtEnd(10);
        dll.insertAtBeginning(5);
        dll.insertAtEnd(20);
        dll.insertAfter(10, 15);
        dll.displayForward();
        dll.displayBackward();

        System.out.println("Search 15: " + dll.search(15));
        dll.delete(10);
        System.out.println("After deleting 10:");
        dll.displayForward();
        dll.displayBackward();
    }
}
