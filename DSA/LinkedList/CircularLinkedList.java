public class CircularLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node tail; // tail.next is always head

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
            return;
        }
        newNode.next = tail.next;
        tail.next = newNode;
    }

    public void insertAtEnd(int data) {
        insertAtBeginning(data);
        tail = tail.next;
    }

    public boolean delete(int key) {
        if (tail == null) {
            return false;
        }
        Node curr = tail.next;
        Node prev = tail;

        do {
            if (curr.data == key) {
                if (curr == tail && curr.next == tail) {
                    tail = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) {
                        tail = prev;
                    }
                }
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != tail.next);

        return false;
    }

    public boolean search(int key) {
        if (tail == null) {
            return false;
        }
        Node curr = tail.next;
        do {
            if (curr.data == key) {
                return true;
            }
            curr = curr.next;
        } while (curr != tail.next);
        return false;
    }

    public void display() {
        if (tail == null) {
            System.out.println("Circular List: empty");
            return;
        }
        System.out.print("Circular List: ");
        Node curr = tail.next;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != tail.next);
        System.out.println("(back to " + tail.next.data + ")");
    }

    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();
        cll.insertAtEnd(10);
        cll.insertAtEnd(20);
        cll.insertAtBeginning(5);
        cll.insertAtEnd(30);
        cll.display();

        System.out.println("Search 20: " + cll.search(20));
        cll.delete(5);
        cll.delete(30);
        System.out.println("After deleting 5 and 30:");
        cll.display();
    }
}
