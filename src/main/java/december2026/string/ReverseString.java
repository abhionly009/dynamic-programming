package main.java.december2026.string;

public class ReverseString {

    public static void main(String[] args) {

        String str = "Abhinandan sah";

        char [] arr = str.toCharArray();

        for (int i =arr.length-1;i>=0;i--){
            System.out.print( arr[i]);
        }

    }
}
