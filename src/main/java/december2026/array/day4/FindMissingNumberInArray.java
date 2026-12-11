package main.java.december2026.array.day4;

/**
 * Given an array from 1 to N find the missing number
 */
public class FindMissingNumberInArray {

    public static int sumOfGivenArray(int [] arr){
        int sum = 0;

        for (Integer num : arr){
            sum += num;
        }

        return sum;
    }



    public static void main(String[] args) {

        int [] arr = {1,2,3,4};
        int n = arr.length+1;
        System.out.println((n * (n+1)/2) - sumOfGivenArray(arr));
    }

}
