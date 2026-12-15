package main.java.december2026.string;

import java.util.HashMap;
import java.util.Map;

public class Findthecommoncharactersbetweentwostrings {

    public static void main(String[] args) {

        String str1 = "hello";
        String str2 = "world";

        Map<Character,Integer> map = new HashMap<>();

        for (char ch : str1.toCharArray()){
            if (map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }

        for (char ch : str2.toCharArray()){

            if (map.containsKey(ch)){
                System.out.println(" Common char in both string " + ch);
            }

        }

    }
}
