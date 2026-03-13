package BinarySearch;

public class PeakElement {
    // Ques Find Peak Element in O(log n) time
    static int peakElement(int nums[]) {
        int n = nums.length;
        int start = 0, end = n - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] < nums[mid + 1]) {
                start = mid + 1;
            }
            end = mid;
        }
        return start;
    }
}
    class FloorIndexBinarySearch {

        // Returns index of greatest element <= target (rightmost floor)
        // If no such element exists, returns -1
        public static int floorIndex(int[] arr, int target) {
            int low = 0, high = arr.length - 1;
            int ans = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (arr[mid] >= target) {
                    ans = mid;        // mid is a valid floor candidate
                    high = mid - 1;    // try to find a bigger valid value on the right
                } else {
                    low = mid + 1;   // mid too large, go left
                }
            }
            return ans;
        }

        // Quick test
        public static void main(String[] args) {
            int[] a1 = {1, 2, 4, 4, 6, 8};
            System.out.println(floorIndex(a1, 5));  // 3

        }
    }