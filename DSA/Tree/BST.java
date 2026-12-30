import java.util.Scanner;

public class BST {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (root.data > data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    static boolean search(Node root, int data) {
        if (root == null) {
            return false;
        }
        if (root.data == data) {
            return true;
        }
        if (root.data > data) {
            return search(root.left, data);
        }
        return search(root.right, data);
    }

    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(" " + root.data + " ");
            inorder(root.right);
        }
    }

    static void preorder(Node root) {
        if (root != null) {
            System.out.print(" " + root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(" " + root.data + " ");
        }
    }

    static int findMin(Node root) {
        if (root == null) {
            throw new IllegalStateException("BST is empty");
        }
        while (root.left != null) {
            root = root.left;
        }
        return root.data;
    }

    static int findMax(Node root) {
        if (root == null) {
            throw new IllegalStateException("BST is empty");
        }
        while (root.right != null) {
            root = root.right;
        }
        return root.data;
    }

    static Integer findKthMin(Node root, int k) {
        if (k <= 0) {
            return null;
        }
        int[] state = { 0 };
        return findKthMinHelper(root, k, state);
    }

    static Integer findKthMinHelper(Node root, int k, int[] state) {
        if (root == null) {
            return null;
        }
        Integer left = findKthMinHelper(root.left, k, state);
        if (left != null) {
            return left;
        }
        state[0]++;
        if (state[0] == k) {
            return root.data;
        }
        return findKthMinHelper(root.right, k, state);
    }

    static Node deleteVal(Node root, int val) {
        if (root != null) {
            if (root.data == val) {
                if (root.left == null && root.right == null) {
                    return null;
                }
                if (root.left == null) {
                    return root.right;
                }
                if (root.right == null) {
                    return root.left;
                }
                root.data = findMin(root.right);
                root.right = deleteVal(root.right, root.data);
                return root;
            }
            if (root.data > val) {
                root.left = deleteVal(root.left, val);
            } else {
                root.right = deleteVal(root.right, val);
            }
        }
        return root;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Node root = null;
        int choice;

        do {
            System.out.println("\nBinary Search Tree Operations");
            System.out.println("1. Creation of BST");
            System.out.println("2. Search in BST");
            System.out.println("3. Traverse in Inorder");
            System.out.println("4. Traverse in Preorder");
            System.out.println("5. Traverse in Postorder");
            System.out.println("6. Deletion in BST");
            System.out.println("7. Find Minimum");
            System.out.println("8. Find Maximum");
            System.out.println("9. Find k-th Minimum");
            System.out.println("10. Exit\n");
            System.out.print("Enter Choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    root = null;
                    System.out.print("\nBST for how many nodes? ");
                    int n = scanner.nextInt();
                    for (int i = 1; i <= n; i++) {
                        System.out.print("Enter data for node " + i + ": ");
                        int item = scanner.nextInt();
                        root = insert(root, item);
                    }
                    System.out.println("BST with " + n + " nodes is ready to use!!");
                    break;
                case 2:
                    System.out.print("\nSearch for which node? ");
                    int key = scanner.nextInt();
                    System.out.println(search(root, key) ? "Found" : "Not Found");
                    break;
                case 3:
                    System.out.println("\nBST Traversal in INORDER");
                    inorder(root);
                    System.out.println();
                    break;
                case 4:
                    System.out.println("\nBST Traversal in PREORDER");
                    preorder(root);
                    System.out.println();
                    break;
                case 5:
                    System.out.println("\nBST Traversal in POSTORDER");
                    postorder(root);
                    System.out.println();
                    break;
                case 6:
                    System.out.print("\nDelete which node? ");
                    int val = scanner.nextInt();
                    root = deleteVal(root, val);
                    System.out.println("\nDeleted");
                    break;
                case 7:
                    if (root == null) {
                        System.out.println("BST is empty");
                    } else {
                        System.out.println("Minimum element: " + findMin(root));
                    }
                    break;
                case 8:
                    if (root == null) {
                        System.out.println("BST is empty");
                    } else {
                        System.out.println("Maximum element: " + findMax(root));
                    }
                    break;
                case 9:
                    System.out.print("\nEnter k: ");
                    int k = scanner.nextInt();
                    Integer kthMin = findKthMin(root, k);
                    if (kthMin == null) {
                        System.out.println("Invalid k or BST has fewer than " + k + " elements");
                    } else {
                        System.out.println(k + "-th minimum element: " + kthMin);
                    }
                    break;
                case 10:
                    System.out.println("\nTerminating");
                    break;
                default:
                    System.out.println("\nInvalid Option !!! Try Again !!");
                    break;
            }
        } while (choice != 10);

        scanner.close();
    }
}
