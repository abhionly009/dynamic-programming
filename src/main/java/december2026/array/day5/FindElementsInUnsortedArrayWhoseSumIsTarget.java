package main.java.december2026.array.day5;

import java.util.HashSet;
import java.util.Set;

public class FindElementsInUnsortedArrayWhoseSumIsTarget {

    public static void findElements(int [] arr, int target){

        Set<Integer> seen = new HashSet<>();

        for (Integer num: arr){
            int required = target - num;

            if (seen.contains(required)){
                System.out.println(required +" + " + num +" = "+ target);
            }
            seen.add(num);

        }


    }

    public static void main(String[] args) {

        int [] arr = {4,5,1,7,2,6,9};
        findElements(arr,8);

    }
}
