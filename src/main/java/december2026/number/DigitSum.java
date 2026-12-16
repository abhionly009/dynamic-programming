package main.java.december2026.number;

public class DigitSum {

    public static int findDigitSum(int input){

        int sum =0;

        while(input>0){
            sum += input % 10;
            input = input/10;

        }

        return sum;
    }

    public static void main(String[] args) {

       int result =  findDigitSum(90);
        System.out.println(result);
    }
}
