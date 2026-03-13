package Hashing_Java;
import java.util.Arrays;
import java.util.HashSet;

public class LongestSequence {
    static int longest_sequence(int[] nums) {
        if (nums.length == 0) return 0;
        Arrays.sort(nums);

        int max_streak = 1;
        int current_streak = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                if (nums[i] == nums[i - 1] + 1) {
                    current_streak++;
                } else {
                    max_streak = Math.max(max_streak, current_streak);
                    current_streak = 1;
                }
            }
        }
        return Math.max(max_streak, current_streak);
    }
    static int longest_sequence2(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int count=1;
        for(int n:set){
            if(set.contains(n+1)) count++;
            while (set.contains(n+1)){
                set.remove(n+1);

                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
           int nums[]={100,4,2,3,1};  // {0,0,1,2,2,3,4,5}
           int maxlength=longest_sequence(nums);
         System.out.println(maxlength);
    }
}
class Solution {
    static int longestConsecutive(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        int count=0;
        for(int i:nums){
            set.add(i);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int length=1;
                while(set.contains(num+length)){
                    length++;
                }
                count=Math.max(length,count);
            }

        }
        return count;
    }
    public static void main(String[] args) {
        int nums[]={100,4,2,3,1};  // {0,0,1,2,2,3,4,5}
        int maxlength=longestConsecutive(nums);
        System.out.println(maxlength);
    }
}