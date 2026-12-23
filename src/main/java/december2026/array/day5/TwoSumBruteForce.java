package main.java.december2026.array.day5;

public class TwoSumBruteForce {

    public int [] findIndex(int [] arr, int target){

        int [] result = new int[]{-1,-1};

        for (int i=0;i<arr.length;i++){

            for (int j=i+1;j<arr.length;j++){
                if (arr[i]+arr[j] == target){
                   return new int[]{i,j};
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {

        int [] arr = {12,4,1,9,3,7,4};

        int target = 99;

        TwoSumBruteForce sumBruteForce = new TwoSumBruteForce();

        int [] result =  sumBruteForce.findIndex(arr,target);

        System.out.println(result[0] + " " + result[1]);

    }
}
