package ui;

import java.util.*;

public class BobTVSale {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // total TV sets
        int m = sc.nextInt(); // max Bob can carry

        List<Integer> negativePrices = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            if (price < 0) {
                negativePrices.add(price);
            }
        }

        // Sort to get the most negative prices first
        Collections.sort(negativePrices);

        int maxProfit = 0;
        for (int i = 0; i < Math.min(m, negativePrices.size()); i++) {
            maxProfit += -negativePrices.get(i); // negate to get positive earnings
        }

        System.out.println(maxProfit);
    }
}