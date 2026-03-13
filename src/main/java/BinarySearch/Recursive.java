package BinarySearch;

public class Recursive {
    static int binary_search(int nums[],int target){
        int n=nums.length;
        int low=0;
        int high=n-1;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                bsR(nums,mid+1,high,target);
            }
            bsR(nums,low,mid-1,target);

        }
        return -1;
    }
    static int bsR(int nums[],int low,int high,int target){
        return bsR(nums,low,high,target);
    }
    public static void main(String[] args) {
        int nums[]={1,1001,1200,1241,3131,4441,5553};
        int target=1241;
        int ans=binary_search(nums,target);
        System.out.println(ans);
    }
}
