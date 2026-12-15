package main.java.december2026.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class Findduplicatecharactersandtheiroccurrencecounts {

    public static void main(String[] args) {

        String input = "i am abhinandan";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()){
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }

        for (Map.Entry<Character,Integer> entry: map.entrySet()){

            if (entry.getValue()>1){
                System.out.println( entry.getKey() +" is duplicate with " + entry.getValue() + " times");
            }

        }

    }
}
