package day4;

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Bank {

    public static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {

        if (balance<amount) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }

        balance = balance - amount;
        System.out.println("Withdrawal Successful");
        System.out.println("Remaining Balance: " + balance);
    }

    public static void main(String[] args) {

        try {
            withdraw(1000, 10000);   // Change to withdraw(5000, 3000) to test success
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}