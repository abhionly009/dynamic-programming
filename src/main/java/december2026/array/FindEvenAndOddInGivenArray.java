package main.java.december2026.array;

public class FindEvenAndOddInGivenArray {

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};
        int even = 0;
        int odd = 0;

        for (Integer num :arr){
            if (num%2==0){
                even++;
            }else{
                odd++;
            }
        }

        System.out.println("Total even number present inside array " + even);
        System.out.println("Total odd number present inside array " + odd);
    }
}
