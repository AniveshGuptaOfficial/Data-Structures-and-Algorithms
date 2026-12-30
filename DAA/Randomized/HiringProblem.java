import java.util.Arrays;
import java.util.Random;

public class HiringProblem {
    static final Random RANDOM = new Random();

    static void shuffle(int[] arr) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    static int hireAssistant(int[] candidates) {
        int bestRank = Integer.MIN_VALUE;
        int hires = 0;

        for (int rank : candidates) {
            if (rank > bestRank) {
                bestRank = rank;
                hires++;
            }
        }
        return hires;
    }

    static double harmonicNumber(int n) {
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i;
        }
        return sum;
    }

    public static void main(String[] args) {
        int n = 10;
        int[] candidates = new int[n];
        for (int i = 0; i < n; i++) {
            candidates[i] = i + 1;
        }

        shuffle(candidates);
        int singleRunHires = hireAssistant(candidates);
        System.out.println("Random candidate order: " + Arrays.toString(candidates));
        System.out.println("Hires in single run   : " + singleRunHires);

        int trials = 10_000;
        int totalHires = 0;
        for (int t = 0; t < trials; t++) {
            shuffle(candidates);
            totalHires += hireAssistant(candidates);
        }

        System.out.printf("Average hires over %d trials: %.3f%n", trials, (double) totalHires / trials);
        System.out.printf("Expected theoretical hires H_%d : %.3f%n", n, harmonicNumber(n));
    }
}
