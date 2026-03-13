package BinarySearch;

public class TestBs {
    // Ques1
    // input={1,2,2,2,5} target=3;
    // output=4 nums[4]>=target

    static int lowerBound(int nums[], int target) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;   // keep mid because it can be the first >= target
            }
        }

        if (nums[low] >= target) return low;
        return -1;
    }
    static int searchRotated(int nums[], int target) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) return mid;

            // Left half is sorted
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            // Right half is sorted
            else {
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
         int nums[]={4,5,6,7,0,1,2};
         int target=2;
         int ans=searchRotated(nums,target);
        System.out.println(ans);
    }
}
