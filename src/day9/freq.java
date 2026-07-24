package day9;

import java.util.HashMap;

public class freq {
    public static void main(String[] args){
        int arr[]={1,2,1,3,3,4,6};
        HashMap<Integer,Integer>h=new HashMap<>();
        for(int x:arr){
            h.put(x,h.getOrDefault(x,0)+1);
        }
        for(int i:h.keySet()){
            System.out.println(i+"->"+h.get(i));
        }
    }
}
