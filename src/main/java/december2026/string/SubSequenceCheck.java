package main.java.december2026.string;

public class SubSequenceCheck {

    public static boolean isStringSubSequence(String target, String original){
        if (target.isEmpty()){
            return true;
        }

        if(target.length()>original.length()){
            return false;
        }

        int i =0;
        int j =0;

        while (i<target.length() && j<original.length())
        {
            if (target.charAt(i) == original.charAt(j)){
                i++;
            }
            j++;
        }
        return i == target.length();


    }

    public static void main(String[] args) {

        System.out.println(isStringSubSequence("ace","abcdef"));
        System.out.println(isStringSubSequence("bad","abcdef"));

    }
}
