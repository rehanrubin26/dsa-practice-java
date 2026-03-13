package Arrays;

public class Easy {
    static int largest(int arr[]){
        int n=arr.length;
        int max=arr[0];
        int second=0;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                second=max;
                max=arr[i];
            }  else if (arr[i] > second && arr[i] != max) {
                second= arr[i];
            }

        }
        return second;
    }
    static boolean maxi(int nums[]){
        int n=nums.length;
        boolean ans=false;
        for (int i=1;i<n;i++){
            if(nums[i]>nums[i-1]){
                ans=true;
            }
            else{
                if(nums[i]<nums[i-1]){
                    i++;
                }
            }

        }
        return ans;
    }
    static int max_sub(int nums[]){
        int n=nums.length;
        int len=0;
        int max_len=0;
        int count_0=0;
        int count_1=0;

      int i=0,j=1;
      while(i<n && j<n){
          if(nums[i]!=nums[j]){
              len++;

          }
      }
        return len;
    }
    static int gap_index(int nums[]){
        int n=nums.length;
        int min_index=Integer.MAX_VALUE;
        int curr_index=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(nums[i]!=i){
                curr_index=i;
            }
            min_index=Math.min(curr_index,min_index);

        }
        return min_index;
    }
    public static void main(String[] args) {
        int arr[]={0,1,3,5};
        int index=gap_index(arr);
        System.out.println(index);

    }
}
