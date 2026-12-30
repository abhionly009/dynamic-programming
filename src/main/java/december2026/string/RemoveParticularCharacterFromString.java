package main.java.december2026.string;

public class RemoveParticularCharacterFromString {

    public static String remove(String input, char ch){

        StringBuilder sb = new StringBuilder();

        for (int i =0;i<input.length();i++){
                char current = input.charAt(i);
            if (current == ch){

            continue;
            }if (current==' '){
                sb.append(" ");
            }else {
                sb.append(current);
            }

        }

        return new String(sb);

    }

    public static void main(String[] args) {


        String s = "aaj ka ho gaya hai ab nahi karunga ";

        System.out.println(remove(s,'h'));

    }

}
