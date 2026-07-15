package day2;

class Engine {
    void start() {
        System.out.println("Engine starts");
    }
}

public class car {
    String name;
    Engine e;

    car(String name) {
        this.name = name;
        e = new Engine();
    }

    void display() {
        System.out.println("Car Name: " + name);
        e.start();
    }

    public static void main(String[] args) {
        car ob = new car("Ford");
        ob.display();   // Call the method
    }
}