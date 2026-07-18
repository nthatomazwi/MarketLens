
// Nthato Mazwi, first solo project

public class MarketLens {
    public static void main(String[] args) {
        // 1) Storing the prices in an array
        int[] prices = {102, 105, 107, 101, 99, 104, 110, 108};

        // 2) Compute highest, lowest, and average
        int highest = prices[0];
        int lowest = prices[0];
        int sum = prices[0];
        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];
            sum += p;
            if (p > highest) highest = p;
            if (p < lowest) lowest = p;
        }
        double average = (double) sum / prices.length;

        // 3) Compute daily changes, 4) largest gain/loss, 5) count up/down days
        int[] changes = new int[prices.length - 1];
        int largestGain = Integer.MIN_VALUE;   // biggest positive change
        int largestLoss = Integer.MAX_VALUE;   // most negative change
        int upDays = 0;
        int downDays = 0;

        for (int i = 1; i < prices.length; i++) {
            int change = prices[i] - prices[i - 1];
            changes[i - 1] = change;
            if (change > largestGain) largestGain = change;
            if (change < largestLoss) largestLoss = change;
            if (change > 0) upDays++;
            else if (change < 0) downDays++;
        }

        // 6) Print formatted report
        System.out.println("------ STOCK REPORT ------");
        System.out.println();
        System.out.println("Prices");
        System.out.println();
        for (int i = 0; i < prices.length; i++) {
            System.out.println("Day " + (i + 1) + " : " + prices[i]);
            System.out.println();
        }

        System.out.println("Highest Price : " + highest);
        System.out.println();
        System.out.println("Lowest Price : " + lowest);
        System.out.println();
        System.out.printf("Average Price : %.1f%n%n", average);

        System.out.println("Up Days : " + upDays);
        System.out.println();
        System.out.println("Down Days : " + downDays);
        System.out.println();

        // Print largest gain/loss with sign
        System.out.println("Largest Gain : " + (largestGain >= 0 ? "+" + largestGain : String.valueOf(largestGain)));
        System.out.println();
        System.out.println("Largest Loss : " + (largestLoss < 0 ? String.valueOf(largestLoss) : "-" + largestLoss));
        System.out.println();

        // Optional: print daily changes example lines
        System.out.println("Daily Changes (example):");
        for (int i = 0; i < changes.length; i++) {
            int day = i + 2; // change for Day 2 = prices[1]-prices[0]
            int change = changes[i];
            String sign = change > 0 ? "+" : ""; // show + for positive
            System.out.println("Day " + day + " : " + prices[day - 1] + " - " + prices[day - 2] + " = " + sign + change);
        }
    }
}