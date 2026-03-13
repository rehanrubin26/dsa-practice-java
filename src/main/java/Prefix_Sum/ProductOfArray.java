package Prefix_Sum;

import java.util.ArrayList;
import java.util.List;

public class ProductOfArray {

}
 class Solution extends ProductOfArray {
    static int[] prefixSum(int[] nums){
        int ans[]=new int[nums.length];
        ans[0]=1;
        for(int i=1;i<nums.length;i++){
            ans[i]=ans[i-1]*nums[i-1];
        }
        int suffix=1;
        for(int i=nums.length-1;i>=0;i--){
            ans[i]=ans[i]*suffix;
            suffix=suffix*nums[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        for(int i:arr){
            System.out.print(i);
        }
        int ans[]=prefixSum(arr);
        for (int i:ans){
            System.out.print(i+" ");

        }
    }
}
class DemoCollections{
    public static void main(String[] args) {
        int arr[]= {1,2,3,45,1};
        List<Integer> list=new ArrayList<>();
        for(int i:arr){
            list.add(i);

        }
        System.out.println(list);

        for(int i:list){
            arr[i]=i;

        }
        System.out.print(arr);
    }
}