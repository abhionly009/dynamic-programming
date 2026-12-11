package main.java.december2026.array.day3;

public class SortAnArrayInDescendingOrder {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        for (int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){

                if (arr[i]<arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }

            }

        }

        for(Integer num : arr){
            System.out.print( " " +  num);
        }
    }
}
