package main.java.december2026.string;

public class CheckWhetherStringContainsOnlyAlphabets {

    public static boolean checkStringContainsAlphabets(String input){

        if (input.isEmpty()){
            return false;
        }

        for (char ch : input.toCharArray()){

            if (!Character.isAlphabetic(ch)){
                return false;
            }

        }

        return true;

    }

    public static void main(String[] args) {

        System.out.println(checkStringContainsAlphabets("aws1"));
        System.out.println(checkStringContainsAlphabets("qw"));


    }
}
