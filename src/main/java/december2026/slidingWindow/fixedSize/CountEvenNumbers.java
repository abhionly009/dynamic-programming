package main.java.december2026.slidingWindow.fixedSize;

import java.util.ArrayList;

public class CountEvenNumbers {

    public static void main(String[] args) {

        int [] arr = {2, 1, 4, 5, 10, 8, 10};
        int evenCount = 0;
        ArrayList<Integer> list = new ArrayList<>();


        int k =3;

        for (int i=0;i<k;i++){
            if (arr[i]%2==0){
                evenCount++;
            }
        }

        list.add(evenCount);
        for (int i=k;i<arr.length;i++){

            if (arr[i-k]%2==0){
                evenCount--;
            } if (arr[i]%2 ==0){
                evenCount++;
            }
            list.add(evenCount);


        }

        System.out.println(list);
    }
}
