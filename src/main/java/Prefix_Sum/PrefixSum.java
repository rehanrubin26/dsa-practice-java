package Prefix_Sum;

public class PrefixSum {
    static int[] prefix_Sum(int nums[]){
        int prefix[] =new int[nums.length];
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        return prefix;
    }
    public static void main(String[] args) {
          int nums[]={1,3,4,11};
          int ans[]=prefix_Sum(nums);
          for(int i:ans){
              System.out.print(i+" ");
          }
    }
}
