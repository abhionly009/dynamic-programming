package main.java.december2026.array.day4;

public class FindLargestNumberIn2Arrays {

    public static void main(String[] args) {

        int [] arr1 = {1,5,2,4,19};
        int [] arr2 = {3,4,32,10};

        int largest = Integer.MIN_VALUE;

       for(Integer num :arr1){
           if (num>largest){
               largest = num;
           }
       }

        for(Integer num : arr2){
            if (num>largest){
                largest = num;
            }
        }

        System.out.println("Largest " + largest);

    }
}
