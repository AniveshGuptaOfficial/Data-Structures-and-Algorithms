public class AVLTree {
    static class Node {
        int key;
        int height;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    private void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    private Node rebalance(Node node) {
        updateHeight(node);
        int balance = getBalance(node);

        // Left Left case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }
        // Left Right case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        // Right Right case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }
        // Right Left case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    public void insert(int key) {
        root = insertNode(root, key);
    }

    private Node insertNode(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }
        if (key < node.key) {
            node.left = insertNode(node.left, key);
        } else if (key > node.key) {
            node.right = insertNode(node.right, key);
        } else {
            return node; // ignore duplicates
        }
        return rebalance(node);
    }

    public void delete(int key) {
        root = deleteNode(root, key);
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    private Node deleteNode(Node node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = deleteNode(node.left, key);
        } else if (key > node.key) {
            node.right = deleteNode(node.right, key);
        } else {
            if (node.left == null || node.right == null) {
                node = (node.left != null) ? node.left : node.right;
            } else {
                Node successor = minValueNode(node.right);
                node.key = successor.key;
                node.right = deleteNode(node.right, successor.key);
            }
        }
        if (node == null) {
            return null;
        }
        return rebalance(node);
    }

    public boolean search(int key) {
        Node curr = root;
        while (curr != null) {
            if (key == curr.key) {
                return true;
            }
            curr = (key < curr.key) ? curr.left : curr.right;
        }
        return false;
    }

    public void printInorder() {
        System.out.print("Inorder : ");
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        System.out.print(node.key + " ");
        inorder(node.right);
    }

    public void printPreorder() {
        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.key + "(bf=" + getBalance(node) + ") ");
        preorder(node.left);
        preorder(node.right);
    }

    public boolean isBalanced() {
        return isBalancedHelper(root);
    }

    private boolean isBalancedHelper(Node node) {
        if (node == null) {
            return true;
        }
        int bf = getBalance(node);
        return Math.abs(bf) <= 1 && isBalancedHelper(node.left) && isBalancedHelper(node.right);
    }

    public static void main(String[] args) {
        AVLTree avl = new AVLTree();
        int[] keys = { 10, 20, 30, 40, 50, 25 };
        for (int key : keys) {
            avl.insert(key);
        }

        System.out.println("After inserting 10, 20, 30, 40, 50, 25:");
        avl.printInorder();
        avl.printPreorder();
        System.out.println("Balanced: " + avl.isBalanced());
        System.out.println("Search 25: " + avl.search(25));

        avl.delete(40);
        avl.delete(30);
        System.out.println("\nAfter deleting 40 and 30:");
        avl.printInorder();
        avl.printPreorder();
        System.out.println("Balanced: " + avl.isBalanced());
    }
}
