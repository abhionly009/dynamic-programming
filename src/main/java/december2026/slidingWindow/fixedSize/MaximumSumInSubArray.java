package main.java.december2026.slidingWindow.fixedSize;

public class MaximumSumInSubArray {

    public static int maxSum(int [] arr, int k){

        int sum =0;
        int maxSum;

        for (int i =0;i<k;i++){

            sum +=arr[i];
        }

        maxSum = sum;

        for (int i=k;i<arr.length;i++){
            sum = sum + arr[i];
            sum = sum- arr[i-k];
            maxSum = Math.max(maxSum,sum);
        }
        return maxSum;
    }

    public static void main(String[] args) {

        int [] arr = {1,5,3,6,2,6,8};
        System.out.println(maxSum(arr,3));


    }
}
