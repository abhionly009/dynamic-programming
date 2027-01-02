package main.java.december2026.string;

import java.util.Stack;

public class ValidParenthesis {

    public static boolean IsAValidParenthesis(String input){

        if (input.length()%2!=0){
            return false;
        }

        Stack<Character> stack = new Stack<>();

        for(char ch :input.toCharArray()){
            if (ch == '('){
                stack.add(')');
            }else if (ch == '{'){
                stack.add('}');
            }else if(ch == '['){
                stack.add(']');
            } else if (stack.isEmpty() || stack.pop()!=ch) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        System.out.println(IsAValidParenthesis(""));
        System.out.println(IsAValidParenthesis("((])"));
        System.out.println(IsAValidParenthesis("({)"));

    }
}
