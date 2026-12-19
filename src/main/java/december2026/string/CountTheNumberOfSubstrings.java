package main.java.december2026.string;

public class CountTheNumberOfSubstrings {

    // brute for mechanism
    public static int countSubString(String input){

        int totalCount =0;

        for (int i =0;i<input.length();i++){
            StringBuilder stringBuilder = new StringBuilder();

            for (int j=i;j<input.length();j++){
                stringBuilder.append(input.charAt(j));
                System.out.println(stringBuilder);
                totalCount++;
            }
        }

        return totalCount;

    }

    // optimised

    public static int totalCountOfSubString(int n){
        return n*(n+1)/2;
    }

    public static void main(String[] args) {
        String input = "abc";
        System.out.println( countSubString(input));
        System.out.println(totalCountOfSubString(input.length()));

    }
}
