package Arrays;

public class KadanesAlgorithm {
    // definition : Kadane's Algorithm is that negative prefix never help to build a sub array sum
    // if running sub array sum become negative start with zero
    //  currSum = max(nums[i], currSum + nums[i])
    //  maxSum = max(maxSum, currSum)
    static int  max_subarray(int nums[]){
        int n=nums.length;
        int curr=nums[0];
        int max_=nums[0];

        for(int i=1;i<n;i++){
            curr=Math.max(nums[i],curr+nums[i]);
            max_=Math.max(curr,max_);
        }
        return max_;
    }
    public static void main(String[] args) {
             int nums[]={-2,1,-3,4,-1,2,1,-5,4};
             int ans=max_subarray(nums);
             System.out.println(ans);
    }
}
