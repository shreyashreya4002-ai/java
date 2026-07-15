package day2;

public class bike implements vechicle {
    public void on() {
        System.out.println("bike start");
    }
    public void off() {
        System.out.println("bike stop");
    }
    public static void main(String[] args){
        vechicle ob=new bike();
        ob.on();
        ob.off();
        ob.display();

    }
}

