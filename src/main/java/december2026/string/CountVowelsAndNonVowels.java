package main.java.december2026.string;

public class CountVowelsAndNonVowels {

    public static int [] count (String str){

        int vowels = 0;
        int consonants = 0;
        String vowelList = "aeiou";

        for (int i =0;i<str.length();i++){
            char ch = Character.toLowerCase(str.charAt(i));

            if (ch >= 'a' && ch <='z'){
                if (vowelList.indexOf(ch)!= -1){
                    vowels++;
                }else{
                    consonants++;
                }
            }
        }

        return new int[]{vowels,consonants};
    }

    public static void main(String[] args) {


       int [] arr =  count("Abhinandan");

        System.out.println("Total number of vowels in given string are " + arr[0]);
        System.out.println("Total number of consonants in given string are " + arr[1]);
    }
}
