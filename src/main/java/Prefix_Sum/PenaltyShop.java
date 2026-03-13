package Prefix_Sum;

public class PenaltyShop {
    public static int bestClosingTime(String customers) {
        if (customers == null || customers.isEmpty()) return 0;

        int n = customers.length();
        int[] prefixN = new int[n + 1];
        int[] suffixY = new int[n + 1];

        // Build prefixN: count of 'N' up to (but not including) j
        for (int i = 0; i < n; i++) {
            prefixN[i + 1] = prefixN[i] + (customers.charAt(i) == 'N' ? 1 : 0);
        }

        // Build suffixY: count of 'Y' from j to end
        for (int i = n - 1; i >= 0; i--) {
            suffixY[i] = suffixY[i + 1] + (customers.charAt(i) == 'Y' ? 1 : 0);
        }

        // Find earliest j with minimum penalty
        int bestJ = 0;
        int bestPenalty = Integer.MAX_VALUE;
        for (int j = 0; j <= n; j++) {
            int penalty = prefixN[j] + suffixY[j];
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                bestJ = j; // earliest j by default
            }
        }
        return bestJ;
    }
    public static void main(String[] args) {
        String customers="YYNY";
        int n=customers.length();
        System.out.println(n);
        System.out.println(bestClosingTime(customers));
    }
}

class Solution1{
    int numSteps(String s){
        int n=s.length();


        return 0;
    }
}