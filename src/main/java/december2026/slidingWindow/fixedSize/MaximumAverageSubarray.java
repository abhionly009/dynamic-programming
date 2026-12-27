package main.java.december2026.slidingWindow.fixedSize;


public class MaximumAverageSubarray {

    public static void main(String[] args) {

        int [] arr = {2,1,5,1,3,2};
        int k =3;
        double average = 0;
        double sum = 0;
        double maxAverage ;

        for (int i=0;i<k;i++){
             sum += arr[i];
            average = sum/k;
        }
        maxAverage = average;

        System.out.println(maxAverage);

        for (int i=k;i<arr.length;i++){
            sum += arr[i];
            sum -= arr[i-k];
            average = sum/k;
            maxAverage = Math.max(maxAverage,average);
        }

        System.out.println(maxAverage);



    }
}
