package main.java.december2026.number;

public class GenerateFibonacciSeries {

    public static void fibonacciSeries(int limit){

        int first = 0;
        int second = 1;
        for (int i= 0;i<limit;i++){
            System.out.print(first + (i< limit-1 ? ",":"\n"));
            int next = first+second;

            first = second;
            second = next;


        }

    }

    public static void main(String[] args) {

        int limit = 12;

        fibonacciSeries(limit);

    }
}
