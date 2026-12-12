package main.java.december2026.array.day4;

public class FindSmallestIn2Arrays {

    public static void main(String[] args) {

        int [] arr1 = {1,5,-2,4,19};
        int [] arr2 = {3,4,32,10};

        int smallest = Integer.MAX_VALUE;

        for (Integer num : arr1){
            if (num<smallest){
                smallest = num;
            }
        }

        for (Integer num : arr2){
            if (num<smallest){
                smallest = num;
            }
        }

        System.out.println(" The smallest number between 2 arrays is " + smallest);


    }
}
