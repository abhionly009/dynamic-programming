package main.java.december2026.string;

import java.util.HashMap;
import java.util.Map;

public class FindAbsentCharacterInSecondString {

    public static void main(String[] args) {

        String str = "java";

        String str2 = "jawa";

        Map<Character,Character> map = new HashMap<>();

        for (char ch : str2.toCharArray()){
            map.put(ch,ch);
        }

        for (char ch : str.toCharArray()){

            if (!map.containsKey(ch)){
                System.out.println(ch +" is absent in "+ str2);
            }
        }

    }
}
