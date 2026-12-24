package main.java.december2026.stream.stringProblems;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurrenceOfEachCharacter {

    public static void countOccurrence(String input){

        Map<Character, Long> collect = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting()
        ));
        System.out.println(collect);
    }
    
    public static void main(String[] args) {
        
        String str = "programming";

        countOccurrence(str);
    }
}
