package main.java.december2026.array;

import java.util.Arrays;

public class MergeTwoArraysIntoThirdArray {


    public static void main(String[] args) {

        int [] arr1 = {1,2,4,2,5};
        int [] arr2 = {13,42,9,3,16};

        int [] result = new int[arr1.length + arr2.length];

        int counter= 0;

        for(Integer num :arr1){
            result[counter++] = num;
        }

        for(Integer num: arr2){
            result[counter++] =num;
        }


        System.out.println(Arrays.toString(result));
    }

}
