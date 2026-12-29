package main.java.december2026.string;

public class LengthOfLastWord {

    public static int length(String input){

        String [] arr = input.split("\\s+");

        return arr[arr.length-1].length();


    }

    public static void main(String[] args) {

        String sentence = "Hi  I am abhinandan and I work in software industries as java developer";

        System.out.println(length(sentence));

    }
}
