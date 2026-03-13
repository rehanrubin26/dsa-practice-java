package Hashing_Java;

import java.util.HashMap;

public class Hashing_prefix {
   static int subarray(int nums[],int k){
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
        int currsum=0;
        int count=0;
        map.put(0,1);
        for(int num:nums){
            currsum+=num;
            if(map.containsKey(currsum-k)){
                count+=map.get(currsum-k);

            }
            map.put(currsum,map.getOrDefault(currsum,0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int nums[]={1,2,3};
        int k=3;
        int ans=subarray(nums,k);
        System.out.println(ans);
    }
}
