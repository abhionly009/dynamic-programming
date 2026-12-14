package main.java.december2026.string;

public class CountDigitsAlphabetAndSpecialCharacters {

    public static void main(String[] args) {

        String str = "I am abhinandan I have 8 years of experience! @ coding";

        int digits = 0;
        int alpha = 0;
        int special = 0;
        int spaces = 0;

        for (int i =0;i<str.length();i++){
            char ch = str.charAt(i);
            if (Character.isLetter(ch)){
                alpha++;
            }if (Character.isDigit(ch)){
                digits++;
            }if (Character.isSpaceChar(ch)){
                spaces++;
            }
            if (!Character.isLetterOrDigit(ch) && !Character.isSpaceChar(ch)){
                special++;
            }

        }

        System.out.println(" Total number of alphabets in given string are " + alpha);
        System.out.println(" Total number of digits in given string are " + digits);
        System.out.println(" Total number of special in given string are " + special);
        System.out.println(" Total number of SPACE in given string are " + spaces);

    }
}
