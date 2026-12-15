package main.java.december2026.string;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class FindFirstNonRepeatingCharacter {

    public static void main(String[] args) {

        String input = "swiss";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(int i =0;i<input.length();i++){
            char ch = input.charAt(i);
            if (map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }


        Set<Map.Entry<Character, Integer>> entries = map.entrySet();

        for (Map.Entry<Character,Integer> entry :entries){

            if (entry.getValue() ==1){
                System.out.println("First non repeating character is " + entry.getKey());
                break;
            }

        }


    }
}
