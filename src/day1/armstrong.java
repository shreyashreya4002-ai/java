package day1;

import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("enter a value=");
        int n = ob.nextInt();
        int temp = n, count = 0, sum = 0;

        while(temp!=0){
            count++;
            temp=temp/10;
        }
        temp=n;
        while(temp!=0) {
            int d=temp%10;
            sum=sum+(int)Math.pow(d,count);
            temp=temp/10;
        }
        if(n==sum){
            System.out.println("it is armstrong");
        }
        else{
            System.out.println("not armstrong");
        }

    }
}
