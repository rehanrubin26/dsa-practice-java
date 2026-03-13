package Strings_Java;

import java.util.HashSet;
import java.util.concurrent.RecursiveTask;

public class NonRepeatingString {
    static String nonRepeat(String s, int k) {
        if (s == null || k <= 0 || k > s.length()) return "";

        // counts of characters in current window
        java.util.Map<Character, Integer> freq = new java.util.HashMap<>();
        int i = 0;     // left pointer (start of window)

        for (int j = 0; j < s.length(); j++) {   // right pointer (end of window)
            char c = s.charAt(j);
            freq.put(c, freq.getOrDefault(c, 0) + 1);

            // Keep window size <= k by moving i
            while (j - i + 1 > k) {
                char left = s.charAt(i++);
                int cnt = freq.get(left);
                if (cnt == 1) freq.remove(left);
                else freq.put(left, cnt - 1);
            }

            // At this point, window size == k
            if (j - i + 1 == k) {
                // Check if all unique (no frequency > 1)
                boolean allUnique = true;
                for (int val : freq.values()) {
                    if (val > 1) { allUnique = false; break; }
                }
                if (allUnique) return s.substring(i, j + 1);  // first valid window
            }
        }
        return "";
    }

    public static void main(String[] args) {
        String ans="abbcedeffa";
        int k=4;
        System.out.println(nonRepeat(ans,k));
    }
}
