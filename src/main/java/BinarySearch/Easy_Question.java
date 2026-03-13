package BinarySearch;

public class Easy_Question {
    // Iterative Binary Search
    static int binary_search(int nums[],int key){
        int n=nums.length;
        int l=0,r=n-1;
        while (l<=r){
            int mid=l+(r-l)/2; // resolve overflow condition
            if(nums[mid]==key){
                return mid;
            }
            if(nums[mid]<key){
                l=mid+1;
            }
            else{
                r=mid-1;
            }

        }
        return -1;
    }
    // Recursive approach
    static int binarySearch(int nums[],int target){
        int n=nums.length;
        int low=0;
        int high=n-1;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
               // binary_search(nums,low,mid+1)
            }else{
              //  binary_search(nums,low,mid-1);
            }
        }
        return low;
    }

    public static void main(String[] args) {
         int nums[]={3,3,7,7,10,11,11};
         //int key=100;
       //  int ans=peakElementIndex(nums);
       // System.out.println("Found the element at index = "+ans);

    }
}
