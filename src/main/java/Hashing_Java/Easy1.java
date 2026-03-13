
package Hashing_Java;

import java.util.HashMap;
import java.util.HashSet;

public class Easy1 {

    // Q1 Count frequency of each element
    static HashMap<Integer, Integer> countFreq(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        return map;
    }

    // Q2 Check if two arrays are equal (order doesn't matter)
    static boolean areEqual(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int x : arr1) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        for (int x : arr2) {
            if (!map.containsKey(x)) return false;

            int newCount = map.get(x) - 1;
            if (newCount == 0) map.remove(x);
            else map.put(x, newCount);
        }

        return map.isEmpty();
    }

    // Q3 First non-repeated element
    static int firstNonRepeated(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }

        for (int x : nums) {
            if (freq.get(x) == 1) return x;
        }
        return -1;
    }

    // Q4 Two Sum (returns true if any pair exists)
    static boolean twoSum(int[] nums, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for (int x : nums) {
            int needed = target - x;
            if (seen.contains(needed)) return true;
            seen.add(x);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 1, 4};
        int target = 50;
        System.out.println(twoSum(arr, target));
    }
}
