package day9;

import java.util.HashSet;
public class hashset {
    public static void main(String[] args){
        HashSet<Integer>hs=new HashSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(20);
        hs.add(10);
        System.out.println(hs);
        System.out.println(hs.contains(20));
        hs.remove(10);
        System.out.println(hs.size());
    }
}

