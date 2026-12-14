package main.java.december2026.string;

public class FindFirstAndLastCharacterOfGivenString {

    public static void main(String[] args) {

        String str = "Java programming ";

        char firstChar = str.charAt(0);

        char lastChar = str.charAt(str.length()-1);

        System.out.println( "First char "+firstChar);

        System.out.println("Last Char "+lastChar);



    }
}
