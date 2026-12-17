package main.java.december2026.number;

public class CheckPalindrome {

    public static boolean isPalindrome(int input){
        int reversedNumber = 0;
        int original = input;
        while (input>0){
            int rem = input %10;
            reversedNumber = (reversedNumber*10) + rem;
            input = input/10;
        }
        System.out.println(reversedNumber +" "+ original);

        return reversedNumber == original;
    }
    public static void main(String[] args) {

        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome(124));

    }
}
