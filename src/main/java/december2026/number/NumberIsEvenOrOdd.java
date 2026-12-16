package main.java.december2026.number;

public class NumberIsEvenOrOdd {

    public static boolean isEven(int input){
        return input%2==0;
    }

    public static void main(String[] args) {

        int input = 13;

        System.out.println("Given number " + input + " is even " + isEven(input));

    }
}
