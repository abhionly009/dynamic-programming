package main.java.december2026.string;

public class ReverseOrderOfWordsInSentence {

    public static String reverse(String word){

        StringBuilder stringBuilder = new StringBuilder();

        char [] arr = word.toCharArray();

        for (int i =arr.length-1;i>=0;i--){
            stringBuilder.append(arr[i]);
        }

        return new String(stringBuilder);
    }

    public static void reverseIt(String input){

        String [] arr = input.split(" ");
        StringBuilder result = new StringBuilder();
        for(String str: arr){
            result.append(reverse(str));
            result.append(" ");
        }

        System.out.println(result);


    }

    public static void main(String[] args) {

        reverseIt("Hello world I am Java Developer");

    }
}
