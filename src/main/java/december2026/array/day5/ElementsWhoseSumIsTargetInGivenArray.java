package main.java.december2026.array.day5;

public class ElementsWhoseSumIsTargetInGivenArray {

    public static void findElements(int [] arr, int target){

      int left =0;
      int right = arr.length-1;

      while (left<right){
          int sum = arr[left]+arr[right];
          if (sum == target){
              System.out.println(arr[left] + " + " + arr[right] +" = " + target);
              left++;
          }
          else if (sum<target){
              left++;
          }else {
              right--;
          }
      }

    }

    public static void main(String[] args) {

        int [] arr = {1,2,2,3,4,5,6,9};

        findElements(arr,8);

    }
}
