package main.java.december2026.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindFrequencyOfEachCharacterInString {

    public static void main(String[] args) {

        String input = "java programming # be programmer";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for (int i =0;i<input.length();i++){
            char ch = input.charAt(i);
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }

        }

        System.out.println(map);


    }
}
