package TwoPointers;

import java.util.HashSet;

public class Longest_Substring {
    // Q1 Find the length of longest substring without repeating character;
    // input s="abcabcbb";
    // output len=3;
    static int longest(String s){
        int maxlen=0;
        int i=0;
        int j=0;
        char ch[]=s.toCharArray();
        HashSet<Character> set=new HashSet<>();
        int n=ch.length;
        while (i<n && j<n){

            if(!set.contains(ch[j])){
                set.add(ch[j]);
                j++;
                maxlen=Math.max(maxlen,j-i);

            }
            else {
                if(set.contains(ch[i])){
                    set.remove(ch[i]);
                    i++;

                }
            }
        }


        return maxlen;
    }
    public static void main(String[] args) {
          String str="abcabcbbknbv";
          int len=longest(str);
        System.out.println(len);
    }
}
