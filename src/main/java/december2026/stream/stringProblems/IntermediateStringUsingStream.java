package main.java.december2026.stream.stringProblems;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class IntermediateStringUsingStream {

    //Count frequency of each character
    public static void countFrequencyOfEachCharacter(String input){

        Map<Character, Long> collect = input.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        collect.entrySet().stream().forEach(System.out::println);

    }

    // Find duplicate characters
    public static void findDuplicateCharactersInString(String input){

        input.chars().mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue()>1)
                .forEach(System.out::println);
    }


    // Find unique characters
    public static void findUniqueCharactersInString(String input){
        input.chars().mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue()==1)
                .forEach(System.out::println);
    }

    // Find the first non-repeating character
    public static void firstNonRepeatingCharacter(String input){
        Optional<Map.Entry<Character, Long>> first = input.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() == 1).findFirst();
        System.out.println(first.get().getKey());
        System.out.println(first.get().getValue());

    }

    // Find the first repeating character
    public static void findFirstRepeatingCharacter(String input){
        input.chars().mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue()>1)
                .findFirst().stream().forEach(System.out::println);

    }

    // Find the maximum occurring character
    public static void findMaximumOccurringCharacter(String input){
    input.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).
        entrySet().stream().max(Comparator.comparing(Map.Entry::getValue))
            .stream().forEach(System.out::println);

    }

    // Find the second most frequent character
    public static void findSecondMostOccurringCharacter(String input){
        input.chars().mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().sorted(Comparator.comparing(Map.Entry::getValue,Comparator.reverseOrder()))
                .skip(1).limit(1).forEach(System.out::println);

    }

    // Check whether two strings are anagrams
    public static boolean checkTwoStringsAreAnagram(String input1, String input2){
       return input2.toLowerCase().chars().sorted().boxed().toList()
               .equals(input1.toLowerCase().chars().sorted().boxed().toList());
    }

    public static void main(String[] args) {

        countFrequencyOfEachCharacter("abhinandan shah");
        findDuplicateCharactersInString("abhinandan shah");
        findUniqueCharactersInString("abhinandan");

        firstNonRepeatingCharacter("swiss");

        findFirstRepeatingCharacter("jorawar");

        findMaximumOccurringCharacter("abhinandan shah");

        findSecondMostOccurringCharacter("abhinandan shah");

        System.out.println( checkTwoStringsAreAnagram("SILENT","LISTEN"));
        System.out.println( checkTwoStringsAreAnagram("coal","loca1"));
    }
}
