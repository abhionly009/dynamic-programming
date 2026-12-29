package main.java.december2026.binarySearch;

/**
 * Given a sorted array search an element
 * I will be choosing binary search because array is sorted
 */
public class PlainBinarySearch {

    public static int findIndex(int [] arr,int target){
        int low = 0;
        int high = arr.length-1;

        while (low<=high) {
            int mid = (low+high)/2;
            if(arr[mid]== target){
                return mid;
            }
            if ( arr[mid]<target) {
                low = mid+1;
            }
            if ( arr[mid]>target) {
               high = mid-1;
            }
        }
        return -1;

    }



    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5,6,9,10,11};

        System.out.println(findIndex(arr,11));


}}
