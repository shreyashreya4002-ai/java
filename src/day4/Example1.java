package day4;

import java.util.ArrayList;

public class Example1 {
    public static void main(String[] args){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(1,90);
        System.out.println(list);
        System.out.println(list.get(0));
        list.remove(2);
        System.out.println(list.isEmpty());
    }
}
