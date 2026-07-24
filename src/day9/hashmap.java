package day9;

import java.util.HashMap;
public class hashmap {
    public static void main(String[] args){
        HashMap<Integer,String>map=new HashMap<>();
        map.put(1,"a");
        map.put(2,"b");
        map.put(3,"c");
        System.out.println(map.getOrDefault(4,"not found"));
    }
}
