package day2;

public interface vechicle {
    void on();

    void off();

    default void display() {
        System.out.println("it is bike");
    }
}
