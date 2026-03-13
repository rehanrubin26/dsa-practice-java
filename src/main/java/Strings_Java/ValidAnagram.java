package Strings_Java;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    static boolean valid_angagram(String str1, String str2) {
        boolean result = false;
        if (str1.length() != str2.length()) {
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str1.length(); i++) {
            map.put(str1.charAt(i), map.getOrDefault(str1.charAt(i), 0) + 1);

        }
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (int i = 0; i < str2.length(); i++) {
            map2.put(str2.charAt(i), map2.getOrDefault(str2.charAt(i), 0) + 1);
        }
        if(!map.equals(map2)){
            return  false;
        }
        return true;



    }
    public static void main(String[] args) {
        String str1="tloot";
        String str2="totol";
        System.out.println(valid_angagram(str1,str2));
    }
}
