package main.java.december2026.sort;

import java.util.Arrays;

public class BubbleSort {

    /**
     *
     * Time complexity is O(n2)
     * Space complexity is O(1)
     *
     */

    public static void sortInAscendingOrder(int [] arr){
        int n = arr.length;
        for (int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }


    public static void sortInDescendingOrder(int [] arr){
        int n = arr.length;
        for (int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if (arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int [] arr = {1,2,4,5,2,4,7,9,3};
        sortInAscendingOrder(arr);
        sortInDescendingOrder(arr);
    }
}
