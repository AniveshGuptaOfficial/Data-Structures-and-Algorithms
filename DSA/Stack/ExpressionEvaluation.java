import java.util.ArrayDeque;
import java.util.Deque;

public class ExpressionEvaluation {
    static int applyOperator(int a, int b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> {
                if (b == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                yield a / b;
            }
            case '^' -> (int) Math.pow(a, b);
            default -> throw new IllegalArgumentException("Unsupported operator: " + op);
        };
    }

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    static int evaluatePostfix(String expr) {
        Deque<Integer> stack = new ArrayDeque<>();
        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {
            if (token.length() == 1 && isOperator(token.charAt(0))) {
                int right = stack.pop();
                int left = stack.pop();
                stack.push(applyOperator(left, right, token.charAt(0)));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    static int evaluatePrefix(String expr) {
        Deque<Integer> stack = new ArrayDeque<>();
        String[] tokens = expr.trim().split("\\s+");

        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (token.length() == 1 && isOperator(token.charAt(0))) {
                int left = stack.pop();
                int right = stack.pop();
                stack.push(applyOperator(left, right, token.charAt(0)));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        String postfix = "2 3 1 * + 9 -";
        String prefix = "- + 2 * 3 1 9";

        System.out.println("Postfix expression: " + postfix);
        System.out.println("Postfix result: " + evaluatePostfix(postfix));

        System.out.println("Prefix expression: " + prefix);
        System.out.println("Prefix result: " + evaluatePrefix(prefix));

        String postfixMultiDigit = "100 200 + 2 / 5 * 7 +";
        System.out.println("Multi-digit postfix: " + postfixMultiDigit);
        System.out.println("Multi-digit result: " + evaluatePostfix(postfixMultiDigit));
    }
}
