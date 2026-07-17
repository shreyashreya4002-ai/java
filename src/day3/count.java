package day3;

public class count {

    static void count(int n) {
        if (n == 6) {   // Base case
            return;
        }

        System.out.print(n + " ");
        count(n + 1);
    }

    public static void main(String[] args) {
        count(1);
    }
}