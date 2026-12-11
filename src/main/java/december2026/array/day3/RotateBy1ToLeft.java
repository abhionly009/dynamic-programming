package main.java.december2026.array.day3;

public class RotateBy1ToLeft {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        int temp = arr[0];

        for (int i=0;i<arr.length-1;i++){

            arr[i] = arr[i+1];

        }
        arr[arr.length-1] = temp;

        for (Integer num : arr){
            System.out.print( " " + num);
        }

    }
}
