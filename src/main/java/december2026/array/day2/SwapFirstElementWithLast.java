package main.java.december2026.array.day2;

public class SwapFirstElementWithLast {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        int temp = arr[arr.length-1];
        arr[arr.length-1] = arr[0];
        arr[0] = temp;


        for (Integer num :arr){
            System.out.print( num +" ");
        }
    }
}
