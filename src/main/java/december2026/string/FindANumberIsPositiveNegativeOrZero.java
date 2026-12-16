package main.java.december2026.string;

public class FindANumberIsPositiveNegativeOrZero {

    public static void checkNumber(int input){
        if (input > 0){
            System.out.println("Positive Number");
        }else if (input<0){
            System.out.println("Negative Number");
        }else {
            System.out.println("Zero Number");
        }
    }

    public static void main(String[] args) {

        int input = 13;
        checkNumber(input);


    }

}
