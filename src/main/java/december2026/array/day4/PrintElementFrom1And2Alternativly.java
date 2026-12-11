package main.java.december2026.array.day4;

public class PrintElementFrom1And2Alternativly {


    public static void main(String[] args) {

        int [] arr1 = {1,2,3,4,6};
        int [] arr2 = {10,15,90,100,45};

            int maxLength = Math.max(arr1.length,arr2.length);
        System.out.println(maxLength);
            for (int i=0;i<maxLength;i++){
               if (i<arr1.length){
                   System.out.print(" "+ arr1[i]);
               }if(i<arr2.length){
                   System.out.print(" "+ arr2[i]);
               }
            }





    }
}
