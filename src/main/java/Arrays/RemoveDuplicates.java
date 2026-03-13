package Arrays;

public class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        int pointer=1;
        int n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]!=nums[i-1]){
                nums[pointer]=nums[i];
                pointer++;
            }
        }
        return pointer;
    }
    // Question Remove if greater than x
    static int remove(int arr[],int x){
        int n=arr.length;
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]<=x){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
           int arr[]={3,1,5,2,4,6};
           int ans=remove(arr,3);
        System.out.println(ans);
    }
}
