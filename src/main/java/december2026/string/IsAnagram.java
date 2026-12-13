package main.java.december2026.string;

import java.util.Arrays;

public class IsAnagram {

    public static boolean isAnagram(String str1, String str2){
        char [] arr1 = str1.toCharArray();
        char [] arr2 = str2.toCharArray();

        if (arr2.length != arr1.length){
            return false;
        }

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1,arr2);
    }

    public static void main(String[] args) {


        String str1 = "SILENT";
        String str2 = "LISTEN";

        System.out.println(isAnagram(str1,str2));


    }
}
