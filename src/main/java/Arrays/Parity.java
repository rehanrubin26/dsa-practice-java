package Arrays;
class Parity{
    // Ques 1 Squares of Sorted array

    public static void main(String[] args) {

    }
}
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int left = 0, right = n - 1;
        int idx = n - 1; // fill from the end

        while (left <= right) {
            int leftVal = nums[left];
            int rightVal = nums[right];

            if (Math.abs(leftVal) > Math.abs(rightVal)) {
                ans[idx] = leftVal * leftVal;
                left++;
            } else {
                ans[idx] = rightVal * rightVal;
                right--;
            }
            idx--;
        }
        return ans;
    }
}