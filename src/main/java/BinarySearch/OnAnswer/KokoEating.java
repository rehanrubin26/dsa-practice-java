package BinarySearch.OnAnswer;

public class KokoEating {
    static int eatBanana(int piles[],int h){
        int low=1;
        int high=0;
        for(int pile:piles){
            high=Math.max(pile,high);
        }
        int answer=high;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(canEat(piles,mid,h)){
                answer=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return answer;
    }
    static boolean canEat(int piles[],int k,int h){
        int hours=0;
        for(int pile:piles){
            hours+=(pile+k-1)/k;
        }
        return hours<=h;
    }
    public static void main(String[] args) {
         int piles[]={30,11,23,4,20};
         int ans=eatBanana(piles,6);
        System.out.println(ans);
    }
}
