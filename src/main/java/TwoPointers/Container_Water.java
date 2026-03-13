package TwoPointers;

public class Container_Water {
    // Q1 Container with most water
    static int water(int nums[]){
        int ans=0;
        int maxarea=0;
        int i=0,j=nums.length-1;
        while (i<j){
            maxarea=Math.min(nums[i],nums[j])*(j-i);
            if(nums[i]<nums[j]){
                i++;
            }
            j--;

        }
        return maxarea;
    }
    public static void main(String[] args) {

    }
}
