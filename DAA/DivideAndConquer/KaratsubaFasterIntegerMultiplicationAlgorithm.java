import java.math.BigInteger;
import java.util.Scanner;

public class KaratsubaFasterIntegerMultiplicationAlgorithm {
    static int nextPowerOfTwo(int n) {
        int power = 1;
        while (power < n) {
            power *= 2;
        }
        return power;
    }

    static String padLeft(String num, int targetLength) {
        if (num.length() >= targetLength) {
            return num;
        }
        return "0".repeat(targetLength - num.length()) + num;
    }

    static String[] padZeros(String num1, String num2) {
        int maxLen = Math.max(num1.length(), num2.length());
        int newLen = nextPowerOfTwo(maxLen);
        return new String[] { padLeft(num1, newLen), padLeft(num2, newLen) };
    }

    static BigInteger karatsuba(String num1, String num2) {
        String[] padded = padZeros(num1, num2);
        num1 = padded[0];
        num2 = padded[1];
        int n = num1.length();

        if (n == 1) {
            return BigInteger.valueOf((long) (num1.charAt(0) - '0') * (num2.charAt(0) - '0'));
        }

        int half = n / 2;
        String xh = num1.substring(0, half);
        String xl = num1.substring(half);
        String yh = num2.substring(0, half);
        String yl = num2.substring(half);

        BigInteger a = karatsuba(xh, yh);
        BigInteger d = karatsuba(xl, yl);

        String sumX = new BigInteger(xh).add(new BigInteger(xl)).toString();
        String sumY = new BigInteger(yh).add(new BigInteger(yl)).toString();
        BigInteger e = karatsuba(sumX, sumY).subtract(a).subtract(d);

        BigInteger tenPowN = BigInteger.TEN.pow(n);
        BigInteger tenPowHalf = BigInteger.TEN.pow(half);
        return a.multiply(tenPowN).add(e.multiply(tenPowHalf)).add(d);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first integer: ");
        String num1 = scanner.next();
        System.out.print("Enter the second integer: ");
        String num2 = scanner.next();

        String[] padded = padZeros(num1, num2);
        num1 = padded[0];
        num2 = padded[1];

        System.out.println("\nNumbers after padding (if needed):");
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);

        int len = num1.length();
        if ((len & (len - 1)) == 0) {
            System.out.println("The length of the numbers is already a power of 2.");
        } else {
            System.out.println("The numbers have been padded to make their length a power of 2.");
        }

        BigInteger product = karatsuba(num1, num2);
        System.out.println("\nProduct of the numbers: " + product);
        scanner.close();
    }
}
