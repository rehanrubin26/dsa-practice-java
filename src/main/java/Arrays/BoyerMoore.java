package Arrays;

public class BoyerMoore {
    //Assume the first element is the majority candidate.

    //Maintain a counter to track the frequency balance.

    //If the same element appears, increase the count.

    //If a different element appears, decrease the count.

    //When count becomes 0, change the candidate.

    static int majority(int nums[]){
        int n=nums.length;
        int count=0;
        int ans=nums[0];
        for(int num:nums){
            if(num==ans){
                count++;
            }else{
                count--;
                if(count<0){
                    ans=num;
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
         int ans[]={21,232,42,10,10,10,414};
         int an1=majority(ans);
        System.out.println(an1);
    }
}
