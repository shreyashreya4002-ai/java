package day5;

import java.util.Stack;

public class Palindrome {
    boolean check(String str){
        Stack<Character>s=new Stack<>();
        for(char c:str.toCharArray()){
            s.push(c);
        }
        int i=0;
        while (!s.empty()){
            if (s.peek() !=str.charAt(i)){
                return false;
            }
            i++;
            s.pop();
        }
        return true;
    }
    public static void main(String[] args) {
        Palindrome p = new Palindrome();
        System.out.println(p.check("nayan"));
    }
}
