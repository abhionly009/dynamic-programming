package main.java.december2026.array.day5;

import java.util.LinkedHashMap;
import java.util.Map;

public class TwoSumUsingHashMap {

    public static int [] findIndex(int [] arr, int target){

        Map<Integer,Integer> map = new LinkedHashMap<>();
        int [] result = new int []{-1,-1};

        for (int i=0;i<arr.length;i++){

            if (map.containsKey(target-arr[i])){
                result[0] = i;
                result[1] = map.get(target-arr[i]);
            }
            map.put(arr[i],i);
        }
        return result;
    }

    public static void main(String[] args) {

        int [] sortedArray = {2,5,6,8,9,11,15};
        int target = 17;
        int [] result =  findIndex(sortedArray,target);

        System.out.println(result[0] + " " + result[1]);

        int [] unsortedArray = {3,5,2,3,8,7,11,9};

        target = 20;

        int [] res = findIndex(unsortedArray,target);

        System.out.println(res[0] +" " + res[1]);


    }
}
