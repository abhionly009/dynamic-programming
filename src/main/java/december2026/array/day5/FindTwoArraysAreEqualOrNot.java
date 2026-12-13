package main.java.december2026.array.day5;

public class FindTwoArraysAreEqualOrNot {

    public static void main(String[] args) {

        int [] arr1 = {12,30,45};
        int [] arr2 = {12,30,45};

        boolean isEqual = true;

        int i =0,j=0;

        if (arr1.length != arr2.length){
            isEqual = false;
        }

        while (i<arr1.length && j<arr2.length){
            if (arr1[i++] != arr2[j++]){
                isEqual = false;
            }
        }

        System.out.println(isEqual);
    }
}
