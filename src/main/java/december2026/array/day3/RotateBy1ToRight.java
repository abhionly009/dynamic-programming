package main.java.december2026.array.day3;

public class RotateBy1ToRight {

    public static void main(String[] args) {


        int [] arr = {11,20,13,2,7,25};

        int temp = arr[arr.length-1];

        for (int i = arr.length-1;i>0;i--){

            arr[i] = arr[i-1];

        }

        arr[0] = temp;

        for (Integer num : arr){
            System.out.print( num + " ");
        }


    }
}
