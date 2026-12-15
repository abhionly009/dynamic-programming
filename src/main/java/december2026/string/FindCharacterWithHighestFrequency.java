package main.java.december2026.string;

import java.util.LinkedHashMap;
import java.util.Map;


public class FindCharacterWithHighestFrequency {

    public static void findHighestFrequencyCharacter(String input){

        int maxCount = 0;
        char maxChar = ' ';
        Map<Character,Integer> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()){
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else {
                map.put(ch,1);
            }
        }


        for (Map.Entry<Character,Integer> entry : map.entrySet()){
            if (entry.getValue()>maxCount){
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        System.out.println("Max count for any character in string " + maxChar + " with count of " + maxCount) ;


    }

    public static void main(String[] args) {

        String input = "aabbcc";

        findHighestFrequencyCharacter(input);
    }

}
