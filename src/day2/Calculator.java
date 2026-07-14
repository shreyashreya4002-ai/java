package day2;

public class Calculator {
    void caci(int a,int b){
        System.out.println(a+b);
    }
    void calci(double a,double b){
        System.out.println(a*b);
    }
    void calic(int a,int b,int c){
        System.out.println(a+b/c);
    }
    public static void main(String[] args){
        Calculator c=new Calculator();
        c.caci(7,9);
    }
}
