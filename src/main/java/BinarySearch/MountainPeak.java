package BinarySearch;

public class MountainPeak {
    static int peak_Mountain(int nums[]){
        int n=nums.length;
        int low=0;
        int high=n-1;
        while (low<high){
            int mid=low+(high-low)/2;
            if(mid+1<n && nums[mid]==nums[mid+1]){
                return mid;
            }
            if(mid-1>=n && nums[mid]==nums[mid-1]){
                return mid-1;
            }
            if(mid+1 <n && nums[mid]<nums[mid+1]){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return -1;

    }
    public static void main(String[] args) {
            int arr[]={3,3,7,7,10,11,11};
            int ans=peak_Mountain(arr);
        System.out.println(ans);


    }
}
