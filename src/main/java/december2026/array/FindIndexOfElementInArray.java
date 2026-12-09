package main.java.december2026.array;

public class FindIndexOfElementInArray {

    public static int findIndex(int element, int [] arr){

        for (int i =0 ;i< arr.length;i++){
            if (arr[i] == element){
                return i;
            }
        }
        return -1;

    }

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};

        System.out.println(findIndex(199,arr));

    }
}
