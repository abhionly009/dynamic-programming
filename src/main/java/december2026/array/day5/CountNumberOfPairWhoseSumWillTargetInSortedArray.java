package main.java.december2026.array.day5;

public class CountNumberOfPairWhoseSumWillTargetInSortedArray {

    public static int countPair(int [] arr, int target){

        int left =0;
        int right = arr.length-1;
        int count =0;

        while (left<right){
            int sum = arr[left]+arr[right];
            if (sum==target){
                count++;
                left++;
            }

            else if (sum<target){
                left++;
            }else {
                right--;
            }

        }
        return count;

    }

    public static void main(String[] args) {

        int [] arr = {1,2,2,3,4,5,6,9};
        System.out.println(countPair(arr,8));

    }
}
