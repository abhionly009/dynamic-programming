package main.java.december2026.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class Countthenumberofdistinctcharactersinastring {

    public static void main(String[] args) {

        int distinctChar = 0;

        String input = "hi i am abhinandan";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()){
            if (map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }

        for (Map.Entry<Character,Integer> entry: map.entrySet()){

            if (entry.getValue() ==1){
                System.out.println(entry.getKey());
                distinctChar++;
            }

        }

        System.out.println("Total number of distinct character in given string is " + distinctChar);

    }
}
