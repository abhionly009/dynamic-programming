package main.java.december2026.string;

public class CountOccurrenceOfACharacter {

    public static int count(String str, char ch){
        int totalCount = 0;

        for (int i=0;i<str.length();i++){
            if (str.charAt(i)==ch){
                totalCount++;
            }

        }

        return totalCount;

    }
    public static void main(String[] args) {

        String str = "abhinandan shah";

        char ch = 'a';

        int charCount = count(str,ch);

        System.out.println(ch + " is present in given string in " + str + " " + charCount+ " times." );
    }
}
