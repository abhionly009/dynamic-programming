package main.java.december2026.array.day5;

import java.util.HashMap;
import java.util.Map;

public class FindAllPairsInUnsortedPairAndCountDuplicateAsWell {

    public static void findPairsAndCount(int [] arr, int target){
        int count = 0;
        Map<Integer,Integer> map = new HashMap<>();

        for (Integer num : arr){
            int required = target-num;
            if (map.containsKey(required)){
                for (int i = 0; i < map.get(required); i++) {
                    System.out.println(required + " + " + num + " = " + target);
                    count++;
                }
            }
            map.put(num, map.getOrDefault(num, 0) + 1);


        }

        System.out.println(count);


    }

    public static void main(String[] args) {
        int [] arr = {4,2,5,1,7,2,6,9};

        findPairsAndCount(arr,8);

    }
}
