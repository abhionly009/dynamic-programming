package main.java.december2026.array.day5;

public class TwoSumForSortedArrayUsing2Pointer {

    public int [] findIndex(int [] arr, int target){

        int [] result = new int[]{-1,-1};
        int left = 0;
        int right = arr.length-1;

        while (left<right){

            if (arr[left]+ arr[right]==target){
                return new int[]{left,right};
            }if (arr[left]+arr[right]>target){
                right--;
            } if (arr[left]+arr[right]<target){
                left++;
            }

        }
        return result;
    }

    public static void main(String[] args) {

        int [] arr = {1,4,5,6,7,8,11};

        int target = 14;

        TwoSumForSortedArrayUsing2Pointer twoSumForSortedArrayUsing2Pointer = new TwoSumForSortedArrayUsing2Pointer();

        int [] result = twoSumForSortedArrayUsing2Pointer.findIndex(arr,target);

        System.out.println(result[0] +" " +  result[1]);
    }
}
