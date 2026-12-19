package main.java.december2026.string;

public class CheckWhetherStringContainsOnlyDigits {

    public static boolean checkStringContainsDigitsOnly(String input){

        if (input.isEmpty()){
            return false;
        }

        for (char ch :input.toCharArray()){
            if (!Character.isDigit(ch)){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(checkStringContainsDigitsOnly("123"));
    }
}
