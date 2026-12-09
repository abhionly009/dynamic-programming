package main.java.december2026.array;

public class PrintArrayInReverse {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        System.out.println("Initial Array");
        for (Integer num : arr){
            System.out.print( " "+ num);
        }
        System.out.println();
        System.out.println("Reversed Array");

        for (int i = arr.length-1;i>=0;i--){
            System.out.print( " " + arr[i]);
        }



    }
}
