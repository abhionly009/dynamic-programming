package main.java.string;

public class FindLongestWordInSentence {

    public static void longestWords(String words){
        int maxLen = 0;
        int index = -1;
        String [] arr = words.split("\\s+");

        for (int i =0;i<arr.length;i++){

            if (arr[i].length()>maxLen){
                maxLen = arr[i].length();
                index = i;
            }

        }

        System.out.println(maxLen);
        System.out.println(arr[index]);
    }

    public static void main(String[] args) {

        longestWords("hello I am harshi");

    }
}
