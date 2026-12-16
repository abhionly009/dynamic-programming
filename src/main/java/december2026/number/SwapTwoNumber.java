package main.java.december2026.number;

public class SwapTwoNumber {

    public static void main(String[] args) {

        int a = 13;
        int b = 49;

        System.out.println( "Original value of a is "+a);
        System.out.println( "Original value of b is "+b);

        a = a ^b;
        b = a^b;
        a = a^b;

        System.out.println( "Current value of a is "+a);
        System.out.println( "Current value of b is "+b);

    }
}
