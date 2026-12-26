package main.java.december2026.slidingWindow.fixedSize;

public class AverageSubarray {

    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 6, -1, 4, 1, 8, 2};
        int k = 5;

        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        System.out.println((double) windowSum / k);

        for (int i = k; i < arr.length; i++) {

            windowSum += arr[i];
            windowSum -= arr[i - k];

            System.out.println((double) windowSum / k);
        }
    }
}
