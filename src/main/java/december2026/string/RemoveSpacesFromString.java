package main.java.december2026.string;

public class RemoveSpacesFromString {

    public static void main(String[] args) {

        String input = "Hello I am Abhinandan  I am a Coder  ";
        StringBuilder result = new StringBuilder();
        for (int i =0;i<input.length();i++){

            if (input.charAt(i) != ' '){
                result.append(input.charAt(i));
            }

        }

        System.out.println(new String(result));
    }
}
