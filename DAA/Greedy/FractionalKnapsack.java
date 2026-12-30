import java.util.Scanner;

public class FractionalKnapsack {
    static class Item {
        String name;
        float weight;
        float profit;
        float ratio;

        Item(String name, float weight, float profit) {
            this.name = name;
            this.weight = weight;
            this.profit = profit;
            this.ratio = profit / weight;
        }
    }

    static void greedyKnapsack(int n, Item[] items, float capacity) {
        float totalProfit = 0;
        float totalWeight = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (items[j].ratio < items[j + 1].ratio) {
                    Item temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }

        System.out.println("\nSelected items:");
        System.out.println("Name\tWeight\tProfit\tFraction\tEarned Profit");
        for (int i = 0; i < n; i++) {
            float fraction;
            if (items[i].weight <= capacity) {
                fraction = 1.0f;
                capacity -= items[i].weight;
                totalProfit += items[i].profit;
                totalWeight += items[i].weight;
            } else {
                fraction = capacity / items[i].weight;
                totalProfit += fraction * items[i].profit;
                totalWeight += fraction * items[i].weight;
                capacity = 0;
            }
            System.out.printf("%s\t%.2f\t%.2f\t%.2f\t\t%.2f%n",
                    items[i].name, items[i].weight, items[i].profit, fraction, fraction * items[i].profit);
            if (capacity == 0) {
                break;
            }
        }

        System.out.printf("%nTotal weight: %.2f%n", totalWeight);
        System.out.printf("Total profit: %.2f%n", totalProfit);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of items: ");
        int n = scanner.nextInt();
        Item[] items = new Item[n];

        System.out.print("Enter the capacity of the knapsack: ");
        float capacity = scanner.nextFloat();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name, weight and profit of item " + (i + 1) + ": ");
            String name = scanner.next();
            float weight = scanner.nextFloat();
            float profit = scanner.nextFloat();
            items[i] = new Item(name, weight, profit);
        }

        greedyKnapsack(n, items, capacity);
        scanner.close();
    }
}
