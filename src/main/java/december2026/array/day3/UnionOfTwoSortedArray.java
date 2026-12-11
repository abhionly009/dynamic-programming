package main.java.december2026.array.day3;

public class UnionOfTwoSortedArray {

    public static void main(String[] args) {

        int [] arr1 = {1,2,4,5};
        int [] arr2 = {2,3,5,6,7,9};
        int i =0,j=0;
        int index = 0;
        int [] result = new int[arr1.length + arr2.length];

        int current;

        while (i<arr1.length && j<arr2.length){
                if ((arr1[i]<arr2[j]) ){
                   current = arr1[i++];
                }else  {
                    current = arr2[j++];
                }
            if(index == 0 || result[index-1] != current ){
                result[index++] = current;
            }

        }

        while (i<arr1.length){
            result[index++] = arr1[i++];
        }

        while (j<arr2.length){
            result[index++] = arr2[j++];
        }


        for (int k=0;k<index;k++){
            System.out.print(" " + result[k]);
        }
    }
}
