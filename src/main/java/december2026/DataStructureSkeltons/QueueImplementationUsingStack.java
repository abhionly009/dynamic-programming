package main.java.december2026.DataStructureSkeltons;

import java.util.Stack;

public class QueueImplementationUsingStack {

    Stack<Integer> stack;
    int top =-1;
    public QueueImplementationUsingStack(){

        stack = new Stack<>();
    }

    public void push(int x){
            stack.push(x);
            top++;

    }

    public int pop(){
        if (stack.isEmpty()) {
            return -1;
        }

        int topElement = stack.pop();

        if (stack.isEmpty()) {
            return topElement;
        }

        int result = pop();

        stack.push(topElement);

        return result;
    }

    public int peek(){
        if (stack.isEmpty()) {
            return -1;
        }

        int topElement = stack.pop();

        if (stack.isEmpty()) {
            stack.push(topElement);
            return topElement;
        }

        int result = peek();

        stack.push(topElement);

        return result;
    }

    public boolean empty(){
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        QueueImplementationUsingStack obj = new QueueImplementationUsingStack();
       obj.push(1);
       obj.push(2);
      int peek = obj.peek();
      int pop =  obj.pop();
      boolean emp=  obj.empty();


        System.out.println(peek);
        System.out.println(pop);
        System.out.println(emp);
    }

}
