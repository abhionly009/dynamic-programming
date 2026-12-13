package main.java.december2026.string;

public class Lower2UpperAndViceVersa {

    public static String toLowerCase(String str){

        StringBuilder stringBuilder = new StringBuilder();

        for (int i =0;i<str.length();i++){

            char ch = (char) (str.charAt(i)+32);
            stringBuilder.append(ch);

        }
        return new String(stringBuilder);
    }

    public static String toUpperCase(String str){
        StringBuilder stringBuilder = new StringBuilder();

        for (int i =0;i<str.length();i++){

            char ch = (char) (str.charAt(i)-32);
            stringBuilder.append(ch);

        }
        return new String(stringBuilder);    }

    public static void main(String[] args) {

        String lowerCaseInput = "abhinandan";

        String upperCaseInput = "ATLAS";

        System.out.println(toLowerCase(upperCaseInput));
        System.out.println(toUpperCase(lowerCaseInput));


    }
}
