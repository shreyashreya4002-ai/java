package day8;

import java.util.Arrays;
import java.util.Collections;
public class CoinChange {
    public static int coinChange(Integer[] coins,int change) {
        Arrays.sort(coins,Collections.reverseOrder());
        int count=0;
        for (int i=0;i<coins.length;i++) {
            while (change>=coins[i]) {
                change=change-coins[i];
                count++;
            }
        }
        return (change==0)?count:-1;
    }
    public static void main(String[] args) {
        Integer[] coins={1,2,5,10,20,250,100};
        int change=276;
        int result=coinChange(coins,change);
        System.out.println("Minimum number of coins:"+result);
    }
}