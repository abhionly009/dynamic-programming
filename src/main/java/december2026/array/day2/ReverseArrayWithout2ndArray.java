package main.java.december2026.array.day2;

public class ReverseArrayWithout2ndArray {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        int left = 0;
        int right = arr.length-1;

        while (left<right){
            int temp = arr[right];
            arr[right] =arr[left];
            arr[left] = temp;
            left++;
            right--;
        }

        for (int i=0;i<arr.length;i++){
            System.out.print( " " + arr[i]);
        }

    }
}
