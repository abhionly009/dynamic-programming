package main.java.december2026.stream.stringProblems;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Find word frequency in a sentence	groupingBy(), counting()
 * 19	Find the longest word	max()
 * 20	Find the shortest word	min()
 * 21	Find words starting with a particular character	filter()
 * 22	Find the top 3 most frequent words	groupingBy(), sorting()
 * 23	Group words by their length	groupingBy()
 * 24	Find palindrome words	filter()
 * 25	Find the longest palindrome word
 */
public class AdvancedStringUsingStream {

    //Find duplicate words in a sentence
    public static void findDuplicateWordsInSentence(String input){

        Arrays.stream(input.split("\\s+"))

                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue()>1)
                .forEach(System.out::println);


    }

    //  Find word frequency in a sentence
    public static void findFrequencyOfEachWordInSentence(String input){

        Arrays.stream(input.split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().forEach(System.out::println);

    }


    // Find the longest word
    public static void findLongestWord(String input){

        Optional<String> max = Arrays.stream(input.split("\\s+"))
                .max(Comparator.comparing(String::length));

        System.out.println(max.get());

    }

    // Find the shortest word

    public static void findShortestWord(String input){
        Arrays.stream(input.split("\\s+"))
                .min(Comparator.comparing(String::length))
                .stream().forEach(System.out::println);

    }

    //Find words starting with a particular character

    public static void findWordsStartingWithCharacter(String input, String ch){
      Arrays.stream(input.split("\\s+"))
                .filter(string -> string.startsWith(ch))
              .forEach(System.out::println);

    }


    //Find the top 3 most frequent words

    public static void topNMostFrequent(String input, int n){
        Arrays.stream(input.split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().sorted(Comparator.comparing(Map.Entry::getValue,Comparator.reverseOrder()))
                .limit(n).forEach(System.out::println);
    }


    // Group words by their length

    public static void groupWordsByTheirLength(String input){

        Arrays.stream(input.split("\\s+"))
                .collect(Collectors.groupingBy(String::length
                        , TreeMap::new,
                        Collectors.toList()
                ))
                .entrySet().stream().forEach(System.out::println);


    }

    public static void main(String[] args) {

        String input = "java spring java microservices spring java kafka spring kafka kafka kafka ours local";
        findDuplicateWordsInSentence(input);
        findFrequencyOfEachWordInSentence(input);
        findLongestWord(input);
        findShortestWord(input);
        findWordsStartingWithCharacter(input,"z");
        topNMostFrequent(input,3);
        groupWordsByTheirLength(input);
    }
}
