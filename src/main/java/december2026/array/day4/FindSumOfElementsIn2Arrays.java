package main.java.december2026.array.day4;

public class FindSumOfElementsIn2Arrays {

    public static void main(String[] args) {

        int [] arr1 = {1,2,3};

        int [] arr2 = {4,5};

        int totalSum = 0;

        int i =0, j=0;

        while (i<arr1.length && j<arr2.length){

            totalSum += arr1[i++] + arr2[j++];

        }

        while (i<arr1.length){
            totalSum += arr1[i++];
        }

        while (j<arr2.length){
            totalSum += arr2[j++];
        }

        System.out.println(totalSum);
    }
}
