package SlidingWindow;

public class ThreeDistinct {
    static int longest_substring(String str){
        int k=3;
        int distinct=0;
        int ans=0;
        if(k<3)return 0;
        int freq[]=new int[128];
        for(int i=0;i<k;i++) {
            char c = str.charAt(i);

            if (freq[c] == 0) {
                distinct++;
            }freq[c]++;

        }

            if(distinct==k)ans++;
            for(int i=k;i<str.length();i++){
                char in =str.charAt(i);
                char out=str.charAt(i-k);
                if (freq[in] == 0) distinct++;
                freq[in]++;

                // remove outgoing
                freq[out]--;
                if (freq[out] == 0) distinct--;

                if (distinct == k) ans++;
            }

        return ans;

            }


    public static void main(String[] args) {
           int ans=longest_substring("ababbabcadsa");
        System.out.println(ans);
    }
}
