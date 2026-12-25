package main.java.december2026.stream.stringProblems;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BeginnerStringUsingStream {

    // Convert a string into a stream of characters
    public static void convertStringIntoStream(String input){
        input.chars().mapToObj(ch->(char)ch).forEach(System.out::println);
    }

    // Count total characters in a string
    public static long countTotalCharactersInString(String input){
        return input.chars().count();
    }


    // Count vowels in a string

    public static void countVowelsInString(String input){
        long count = input.chars().mapToObj(ch -> (char) ch)
                .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                .count();

        System.out.println(count);

    }

    // Find all vowels in a string
    public static void findAllVowels(String input){
        List<Character> list = input.chars().mapToObj(ch->(char)ch)
                .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                .collect(Collectors.toList());

        list.stream().forEach(System.out::println);

    }

    // Convert string to uppercase
    public static void convertToUpperCase(String input){

        IntStream intStream = input.toLowerCase().chars()
                .map(character -> character - 32);
        intStream.mapToObj(ch->(char)ch).forEach(System.out::println);

    }

//    Remove duplicate characters
    public static void removeDuplicates(String input){
        input.chars().mapToObj(ch->(char)ch)
                .distinct().forEach(System.out::println);

    }

    // Sort characters alphabetically
    public static void sortCharactersAlphabetically(String input){
        input.chars().mapToObj(ch->(char)ch)
                .sorted()
                .forEach(System.out::println);
    }

    // Find the first character
    public static void findFirstCharacter(String input){

        Optional<Character> first = input.chars().mapToObj(ch -> (char) ch)
                .findFirst();

        System.out.println(first.get());

    }


    public static void main(String[] args) {

        convertStringIntoStream("abhi");

        System.out.println(countTotalCharactersInString("abhinandan"));

        countVowelsInString("Abhinandan");

        findAllVowels("Abhinandan");

        convertToUpperCase("Abhinandan");

        removeDuplicates("Abhinandan");

        sortCharactersAlphabetically("Abhinandan");

        findFirstCharacter("Abhinandan");

    }

}
