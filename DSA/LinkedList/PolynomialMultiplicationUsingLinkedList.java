public class PolynomialMultiplicationUsingLinkedList {
    static class Node {
        int coeff;
        int power;
        Node next;

        Node(int coeff, int power) {
            this.coeff = coeff;
            this.power = power;
            this.next = null;
        }
    }

    static Node addNode(Node start, int coeff, int power) {
        Node newNode = new Node(coeff, power);
        if (start == null) {
            return newNode;
        }
        Node ptr = start;
        while (ptr.next != null) {
            ptr = ptr.next;
        }
        ptr.next = newNode;
        return start;
    }

    static void printList(Node ptr) {
        if (ptr == null) {
            System.out.println();
            return;
        }
        while (ptr.next != null) {
            System.out.print(ptr.coeff + "x^" + ptr.power);
            if (ptr.next.coeff >= 0) {
                System.out.print("+");
            }
            ptr = ptr.next;
        }
        System.out.println(ptr.coeff);
    }

    static void removeDuplicates(Node start) {
        Node ptr1 = start;
        while (ptr1 != null && ptr1.next != null) {
            Node ptr2 = ptr1;
            while (ptr2.next != null) {
                if (ptr1.power == ptr2.next.power) {
                    ptr1.coeff = ptr1.coeff + ptr2.next.coeff;
                    ptr2.next = ptr2.next.next;
                } else {
                    ptr2 = ptr2.next;
                }
            }
            ptr1 = ptr1.next;
        }
    }

    static Node multiply(Node poly1, Node poly2) {
        Node poly3 = null;
        Node ptr1 = poly1;
        while (ptr1 != null) {
            Node ptr2 = poly2;
            while (ptr2 != null) {
                int coeff = ptr1.coeff * ptr2.coeff;
                int power = ptr1.power + ptr2.power;
                poly3 = addNode(poly3, coeff, power);
                ptr2 = ptr2.next;
            }
            ptr1 = ptr1.next;
        }
        removeDuplicates(poly3);
        return poly3;
    }

    public static void main(String[] args) {
        Node poly1 = null;
        poly1 = addNode(poly1, 3, 3);
        poly1 = addNode(poly1, 6, 1);
        poly1 = addNode(poly1, -9, 0);

        Node poly2 = null;
        poly2 = addNode(poly2, 9, 3);
        poly2 = addNode(poly2, -8, 2);
        poly2 = addNode(poly2, 7, 1);
        poly2 = addNode(poly2, 2, 0);

        System.out.print("1st Polynomial:- ");
        printList(poly1);

        System.out.print("2nd Polynomial:- ");
        printList(poly2);

        Node poly3 = multiply(poly1, poly2);

        System.out.print("Resultant Polynomial:- ");
        printList(poly3);
    }
}
