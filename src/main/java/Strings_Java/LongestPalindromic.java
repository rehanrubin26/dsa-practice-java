package Strings_Java;

public class LongestPalindromic
{
    static String  longestPalindromic(String str)
    {
        String LPS="";
        for(int i=1;i<str.length();i++){
            int low=i;
            int high=i;
            while (low>=0 && high<str.length()&&str.charAt(low)==str.charAt(high)){
                low--;
                high++;

            }
            String palindrome =str.substring(low+1,high);
            if(palindrome.length()>LPS.length()){
                LPS=palindrome;
            }
            low=i-1;
            high=i;
            while (low>=0 && high<str.length()&&str.charAt(low)==str.charAt(high)){
                low--;
                high++;
            }
            palindrome =str.substring(low+1,high);

            if(palindrome.length()>LPS.length()){
                LPS=palindrome;
            }
        }
        return LPS;
    }
    public static void main(String[] args) {
        String str="abcdabebadf";
        System.out.println(longestPalindromic(str));
    }
}
