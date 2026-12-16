package main.java.december2026.number;

import java.math.BigInteger;

public class ReverseANumber {

    public static int reverseANumber(int input){

        int rem =0;
        int num =0;

        while (input>0){
            rem = input % 10;
            num = rem + num *10;
            input = input/10;
        }
        return num;
    }

    public static void main(String[] args) {

      BigInteger result = BigInteger.valueOf(reverseANumber(123));

        System.out.println(result);
    }
}
