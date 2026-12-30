import java.util.ArrayDeque;
import java.util.Deque;

public class ExpressionTree {
    static class Node {
        String value;
        Node left;
        Node right;

        Node(String value) {
            this.value = value;
        }
    }

    static boolean isOperator(String token) {
        return token.length() == 1 && "+-*/^".indexOf(token.charAt(0)) != -1;
    }

    static Node buildFromPostfix(String postfix) {
        Deque<Node> stack = new ArrayDeque<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            Node node = new Node(token);
            if (isOperator(token)) {
                node.right = stack.pop();
                node.left = stack.pop();
            }
            stack.push(node);
        }
        return stack.pop();
    }

    static void printInorder(Node root) {
        if (root == null) {
            return;
        }
        if (isOperator(root.value)) {
            System.out.print("(");
        }
        printInorder(root.left);
        System.out.print(root.value);
        printInorder(root.right);
        if (isOperator(root.value)) {
            System.out.print(")");
        }
    }

    static void printPreorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.value + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }

    static void printPostorder(Node root) {
        if (root == null) {
            return;
        }
        printPostorder(root.left);
        printPostorder(root.right);
        System.out.print(root.value + " ");
    }

    static double evaluate(Node root) {
        if (root == null) {
            return 0;
        }
        if (!isOperator(root.value)) {
            return Double.parseDouble(root.value);
        }
        double leftVal = evaluate(root.left);
        double rightVal = evaluate(root.right);
        return switch (root.value.charAt(0)) {
            case '+' -> leftVal + rightVal;
            case '-' -> leftVal - rightVal;
            case '*' -> leftVal * rightVal;
            case '/' -> {
                if (rightVal == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                yield leftVal / rightVal;
            }
            case '^' -> Math.pow(leftVal, rightVal);
            default -> throw new IllegalArgumentException("Unknown operator: " + root.value);
        };
    }

    public static void main(String[] args) {
        String postfix = "3 5 + 2 4 - *";
        Node root = buildFromPostfix(postfix);

        System.out.println("Input Postfix : " + postfix);
        System.out.print("Infix         : ");
        printInorder(root);
        System.out.print("\nPrefix        : ");
        printPreorder(root);
        System.out.print("\nPostfix       : ");
        printPostorder(root);
        System.out.println("\nEvaluated     : " + evaluate(root));
    }
}
