package main.java.december2026.string;

public class ImplementIndexOfString {

    public static int findIndex(char ch,String data){

        for(int i=0;i<data.length();i++){
            if (data.charAt(i) == ch){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        char searchedChar = 'a';
        int result = findIndex(searchedChar,"abhinandan");

        System.out.println("Searched Char "+searchedChar  + " "+ (result>-1? "Found at " + result +"th Index": "Not Found") );

    }
}
