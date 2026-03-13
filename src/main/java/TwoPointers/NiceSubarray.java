package TwoPointers;

public class NiceSubarray {
    static int nice_subarray(int nums[],int k){
        int n=nums.length;
        int len=0;
        int ans=0;
        int maxwin=0;
        int minwin=0;
        int i=0,j=1;
        while(i<n && j<n){

            for(int x=0;x<k/2;x++){
                maxwin=Math.max(nums[i],nums[j]);
                minwin=Math.min(nums[i],nums[j]);
                ans=nums[i]-nums[j];
                i++;
                j++;
                len++;
            }
            i++;
            j++;
        }
        return len;
    }
    public static void main(String[] args) {
        int nums[]={8,2,4,7,-1,-10};
        int k=4;
        int ans=nice_subarray(nums,k);
        System.out.println(ans);
    }
}

