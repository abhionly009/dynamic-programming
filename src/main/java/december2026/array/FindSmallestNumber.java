package main.java.december2026.array;

public class FindSmallestNumber {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25,13};

        int smallest = arr[0];

        for (int i =1;i<arr.length;i++){
            if (smallest>arr[i]){
                smallest = arr[i];
            }
        }

        System.out.println(smallest);
    }
}
