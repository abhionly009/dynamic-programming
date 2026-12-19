package main.java.december2026.number;

import java.util.Arrays;

public class SeparateEvenAndOddNumbersInAnArray {



    public static void main(String[] args) {

        int [] arr = {1,3,2,4,5,7,8,11,10};

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {

            if (arr[i] % 2 == 0) {
                i++;
            }
            else if (arr[j] % 2 != 0) {
                j--;
            }
            else {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
