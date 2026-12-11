package main.java.december2026.array.day3;

public class RemoveDuplicatesInArray {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25,2,13,7};
        int [] second = new int[arr.length];
        int index = 0;
        for (int i =0;i<arr.length;i++){

            boolean isDuplicate = false;

            for (int j= i+1;j<arr.length;j++){
                if (arr[i] == arr[j]){
                   isDuplicate = true;
                   break;
                }
            }

            if (!isDuplicate){
                second[index] = arr[i];
                index++;
            }

        }

       for (int i =0;i<index;i++){
           System.out.print( " " + second[i]);
       }

    }
}
