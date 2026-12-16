package main.java.december2026.number;

public class FactorialOfANumber {

    public static int factorial(int data){
        int fact = 1;

       if (data <=1){
           return 1;
       }
       fact = data * factorial(data-1);

        return fact;
    }
    public static void main(String[] args) {

        System.out.println(factorial(7));

    }
}
