package day3;

public class Main {
    static int sod(int n){
            if(n==0){
                return 0;
            }
            return n%10+sod(n/10);
        }
        public static void main(String[] args){
            System.out.println(sod(123));
        }
    }


