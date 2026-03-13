package Strings_Java;

public class Compress {
    static String compress(String str){
        int n=str.length();
        StringBuffer sb=new StringBuffer();
        int count=0;
        for(int i=1;i<n;i++){
            if(str.charAt(i)==str.charAt(i-1)){
                count++;
            }else{
                sb.append(str.charAt(i-1)).append(count);
                count=1;
            }

        sb.append(str.charAt(str.length()-1)).append(count);
        }
        return sb.toString();

    }
    public static void main(String[] args) {
         String str="rehancanrunrightwrong";
         System.out.println(compress(str));
    }
}
class StringCompressor {
    public static String compress(String s) {
        if (s == null || s.isEmpty()) return s; // handle edge cases

        StringBuilder sb = new StringBuilder();
        int count = 1; // count of current char

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++; // same char, increase count
            } else {
                // char changed -> append previous char and its count
                sb.append(s.charAt(i - 1)).append(count);
                count = 1; // reset for new char
            }
        }

        // append the last run
        sb.append(s.charAt(s.length() - 1)).append(count);

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(compress("rrrehhannkkhaan"));   // a2b1c1
             // (empty)
    }
}