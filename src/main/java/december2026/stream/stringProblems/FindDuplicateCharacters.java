package main.java.december2026.stream.stringProblems;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicateCharacters {

    public static void findDuplicate(String input){

        Map<Character, Long> duplicate = input.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting())).
                entrySet().stream().
                filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println(duplicate);

    }

    public static void main(String[] args) {
        findDuplicate("abhinandan shah");
    }
}
