package main.java.december2026.array.day2;

public class CopyAllElementFromOneArrayToAnother {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        int [] second = new int[arr.length];

        for (int i=0;i<arr.length;i++){
            second[i] = arr[i];
        }


        for (Integer num : second){
            System.out.print( num + " ");
        }
    }
}
