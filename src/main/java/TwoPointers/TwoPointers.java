package TwoPointers;

public class TwoPointers {
    // Easy Problems
    //Q1 Two Sum 2
    static int[] twoSum(int nums[],int target){
        int index1=1,index2=1;
        int i=1,j=nums.length-1;
        while (i<=j){
            int sum=nums[i]+nums[j];
            if(target<sum){
                i++;

            }
            else{
                if(target>sum){
                    j--;
                }

            }
            if(target==sum){
                index1=i;
                index2=j;
            }
            i++;
            j--;

        }
        return  new int[]{index1,index2};
    }
    public static void main(String[] args) {
        int nums[]={1,3,1,4,11};
        int target=5;
        int ans[]=twoSum(nums,target);
        for(int i:ans) {
            System.out.println(i);
        }
    }
}
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        throw new IllegalArgumentException("No two sum solution");
    }
}