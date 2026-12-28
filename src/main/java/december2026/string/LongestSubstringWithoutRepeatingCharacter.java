package main.java.december2026.string;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacter {

    public static int findLongestSubString(String input){
        int maxLen = 0;
        int left = 0;
        Map<Character,Integer> map = new HashMap<>();

        for(int right =0; right< input.length();right++){

            char ch = input.charAt(right);
            if (map.containsKey(ch)){
                left = Math.max(left,map.get(ch)+1);
            }
            map.put(ch,right);
            maxLen = Math.max(maxLen,right-left+1);

        }
        return maxLen;
    }

    public static void main(String[] args) {

        System.out.println(findLongestSubString("abcabcdebb"));
    }
}
