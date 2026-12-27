package main.java.december2026.slidingWindow.fixedSize;

import java.util.ArrayList;
import java.util.List;

public class CountZeros {

    public static void main(String[] args) {

        byte [] arr = {1,0,1,0,0,0,1,1,1,1};
        int zeroCount =0;

        int k =3;

        List<Integer> list = new ArrayList<>();

        for (int i=0;i<k;i++){
            if (arr[i]==0){
                zeroCount++;
                list.add(zeroCount);
            }
        }

        for (int i=k;i<arr.length;i++){

            if(arr[i-k] ==0){
                zeroCount--;
            } if (arr[i]==0){
                zeroCount++;
            }
            list.add(zeroCount);

        }

        System.out.println(list);


    }
}
