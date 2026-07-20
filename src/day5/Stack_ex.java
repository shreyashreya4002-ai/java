package day5;

import java.util.Stack;

public class Stack_ex {
    public static void main(String[] args) {
        Stack<Integer>s = new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        System.out.println("Top element:"+s.peek());
        s.pop();
        System.out.println("Top element after pop:"+s.peek());
    }
}