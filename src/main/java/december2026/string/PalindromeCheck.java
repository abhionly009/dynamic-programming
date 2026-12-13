package main.java.december2026.string;

public class PalindromeCheck {

    public static boolean isPalindrome(String str){

        StringBuilder reversedString = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {
            reversedString.append(str.charAt(i));
        }
        return str.equals(new String(reversedString));
    }

    public static void main(String[] args) {

        String str = "madam";

        System.out.println( isPalindrome(str));

    }
}
