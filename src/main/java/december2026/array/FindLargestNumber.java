package main.java.december2026.array;

public class FindLargestNumber {

    public static void main(String[] args) {

        int [] arr = {-11, -20, -13, -2, -7, -25};

        int largest = arr[0];

        for(int i =1;i<arr.length;i++){
            if (largest<arr[i]){
                largest = arr[i];
            }
        }

        System.out.println("Largest number in given array is " + largest);

    }
}
