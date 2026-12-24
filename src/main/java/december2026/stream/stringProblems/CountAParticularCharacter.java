package main.java.december2026.stream.stringProblems;


public class CountAParticularCharacter {

    public static long countCharacter(String input, char s){

       return input.chars().filter(ch->ch==s).count();


    }
    public static void main(String[] args) {

        System.out.println(countCharacter("abhinandan",'a'));
        System.out.println(countCharacter("abhinandan",'z'));

    }
}
