package main.java.december2026.number;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class FindFirstAndLastDigitOfANumber {

    public static int [] firstAndLastDigit(int data){

        data = Math.abs(data);

        int last = data%10;

        while (data>=10){
            data =data/10;
        }
        int first = data;

        return new int[]{first,last};
    }

    public static void main(String[] args) {

        int data = -1435;

       int [] res = firstAndLastDigit(data);

        System.out.println("first digit " + res[0]);
        System.out.println("last digit " + res[1]);

    }

}
