package BinarySearch;

public class SearchRotation {
    static boolean search(int nums[],int target){
        int n=nums.length;
        int low=0;
        int high=n-1;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return true;
            }if(nums[low]== nums[mid] && nums[mid]==nums[high]){
                low++;
                high--;
                continue;
            }
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && nums[mid]>target){
                    high=mid-1;
                }else {
                    low=mid+1;
                }
            }
            // target lies in right half
            if (nums[mid] < target && target <= nums[high]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }


        return false;
        }

    public static void main(String[] args) {
 int nums[]={0,1,1,3,4,5};
 int target=2;
 boolean ans=search(nums,target);
        System.out.println(ans);
    }
}
