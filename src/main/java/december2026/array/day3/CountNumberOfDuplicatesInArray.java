package main.java.december2026.array.day3;

public class CountNumberOfDuplicatesInArray {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25,2,7,13,25,11,20};
        int duplicateCount=0;

        for (int i =0;i<arr.length;i++){

            for (int j = i+1;j<arr.length;j++){

                if (arr[i] == arr[j]){
                    duplicateCount++;
                }

            }
        }

        System.out.println("Total duplicate in array are " + duplicateCount);

    }
}
