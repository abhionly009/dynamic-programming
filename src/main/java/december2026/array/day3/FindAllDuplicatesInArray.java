package main.java.december2026.array.day3;

public class FindAllDuplicatesInArray {

    public static void main(String[] args) {

        int [] arr = {11,20,13,9,2,7,11,2,25,7,9};

        for (int i =0;i<arr.length;i++){

            for (int j = i+1;j<arr.length;j++){

                if (arr[i]==arr[j]){
                    System.out.print( arr[i] +" ");
                }
            }
        }

    }
}
