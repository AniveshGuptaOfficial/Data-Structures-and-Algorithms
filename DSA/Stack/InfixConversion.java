import java.util.ArrayDeque;
import java.util.Deque;

public class InfixConversion {
    static int precedence(char op) {
        return switch (op) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    static boolean isRightAssociative(char op) {
        return op == '^';
    }

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    static String infixToPostfix(String infix) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isLetterOrDigit(c)) {
                output.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop());
                }
                if (!stack.isEmpty()) {
                    stack.pop(); // remove '('
                } else {
                    throw new IllegalArgumentException("Mismatched parentheses in: " + infix);
                }
            } else if (isOperator(c)) {
                while (!stack.isEmpty() && stack.peek() != '('
                        && (precedence(stack.peek()) > precedence(c)
                        || (precedence(stack.peek()) == precedence(c) && !isRightAssociative(c)))) {
                    output.append(stack.pop());
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            char top = stack.pop();
            if (top == '(') {
                throw new IllegalArgumentException("Mismatched parentheses in: " + infix);
            }
            output.append(top);
        }

        return output.toString();
    }

    static String infixToPrefix(String infix) {
        // Reverse infix and swap '(' with ')'
        StringBuilder reversed = new StringBuilder();
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            if (c == '(') {
                reversed.append(')');
            } else if (c == ')') {
                reversed.append('(');
            } else {
                reversed.append(c);
            }
        }

        // Convert reversed expression with adjusted associativity for '^' and left-associative ops
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder postfix = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isLetterOrDigit(c)) {
                postfix.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                } else {
                    throw new IllegalArgumentException("Mismatched parentheses in: " + infix);
                }
            } else if (isOperator(c)) {
                while (!stack.isEmpty() && stack.peek() != '('
                        && (precedence(stack.peek()) > precedence(c)
                        || (precedence(stack.peek()) == precedence(c) && isRightAssociative(c)))) {
                    postfix.append(stack.pop());
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            char top = stack.pop();
            if (top == '(') {
                throw new IllegalArgumentException("Mismatched parentheses in: " + infix);
            }
            postfix.append(top);
        }

        return postfix.reverse().toString();
    }

    public static void main(String[] args) {
        String[] expressions = {
                "A+B*C-D",
                "(A+B)*(C-D)",
                "A+B*(C^D-E)^(F+G*H)-I",
                "A^B^C"
        };

        for (String expr : expressions) {
            System.out.println("Infix   : " + expr);
            System.out.println("Postfix : " + infixToPostfix(expr));
            System.out.println("Prefix  : " + infixToPrefix(expr));
            System.out.println();
        }
    }
}
