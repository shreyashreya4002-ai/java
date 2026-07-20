package day5;

import java.util.LinkedList;
public class c_dll {
    public static void main(String[] args){
        LinkedList<Integer>list=new LinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(11);
        System.out.println(list);
        list.remove(1);
        list.removeFirst();
        list.removeLast();
    }
}
