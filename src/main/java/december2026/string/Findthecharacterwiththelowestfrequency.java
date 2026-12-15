package main.java.december2026.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class Findthecharacterwiththelowestfrequency {

    public static void main(String[] args) {

        String input = "abaabccdeeeddddddd";

        char lowChar = ' ';
        int lowCount = Integer.MAX_VALUE;

        Map<Character,Integer> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()){
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }

        for (Map.Entry<Character,Integer> entry: map.entrySet()){

            if (entry.getValue()<lowCount){
                lowCount = entry.getValue();
                lowChar = entry.getKey();
            }

        }


        System.out.println(lowCount);
        System.out.println(lowChar);
    }
}
