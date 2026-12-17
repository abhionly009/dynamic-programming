package main.java.december2026.number;

public class CheckNumberIsArmstrongOrNot {

    public static boolean isArmStrong(int input){

        int original = input;

        int sum = 0;

        while (input>0){
            int data = input %10;
            sum += data * data *data;
            input = input/10;

        }

        return sum == original;
    }

    public static void main(String[] args) {

       boolean is =  isArmStrong(153);
        System.out.println(is);
    }

}
