package main.java.december2026.array.day2;

public class PrintElementsAtOddIndices {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        for (int i =0;i<arr.length;i++){

            if (i%2!=0){
                System.out.print( arr[i] + " ");
            }

        }

    }
}
