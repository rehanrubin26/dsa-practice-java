package BinarySearch.OnAnswer;

public class Question230 {
    // Q1 Finding sqrt of a number
    static int sqrt(int x){
        if(x<2)return x;
        int low=1;
        int high=x/2;
        int ans=0;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(mid*mid<=x){
                ans=mid;
                low=mid+1;
            }else {
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
         int x=36;
         int ans=sqrt(x);
        System.out.println(ans);
    }
}
