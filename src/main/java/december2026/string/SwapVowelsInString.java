package main.java.december2026.string;


public class SwapVowelsInString {

    public static boolean isVowel(char ch){
        String str = "aeiouAEIOU";
        return str.indexOf(ch) != -1;
    }

    public static void swap(String input){

        char [] arr = input.toCharArray();

        int left =0;
        int right = arr.length-1;


        while (left<right){

            while (left<right && !isVowel(arr[left])){
                left++;
            }

            while (left<right && !isVowel(arr[right])){
                right--;
            }

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;

        }

        System.out.println(new String(arr));

    }

    public static void main(String[] args) {

        swap("hello");

    }
}
