package main.java.december2026.slidingWindow.fixedSize;

public class CountTargetSumWindows {

    public static void main(String[] args) {

        int[] arr = {2, 1, 3, 4, 2, 1, 5};
        int k = 3;
        int target = 6;

        int windowSum = 0;
        int count = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        if (windowSum == target) {
            count++;
        }

        for (int i = k; i < arr.length; i++) {

            windowSum += arr[i];
            windowSum -= arr[i - k];

            if (windowSum == target) {
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}
