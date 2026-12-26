package main.java.december2026.slidingWindow.fixedSize;

import java.util.ArrayDeque;
import java.util.Queue;

public class FirstNegativeInWindow {


        public static void main(String[] args) {

            int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
            int k = 3;

            Queue<Integer> queue = new ArrayDeque<>();

            for (int i = 0; i < arr.length; i++) {

                if (arr[i] < 0) {
                    queue.offer(i);
                }

                while (!queue.isEmpty() && queue.peek() <= i - k) {
                    queue.poll();
                }

                if (i >= k - 1) {
                    System.out.println(
                            queue.isEmpty() ? 0 : arr[queue.peek()]
                    );
                }
            }
        }

}
