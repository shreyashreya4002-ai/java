package day2;
abstract class fan{
    public abstract void on();
    public abstract void off();
    void display(){
        System.out.println("it is celling fan");
    }
    }
    public class celling_fan extends fan {
        public void on(){
            System.out.println("fan is on");
        }
        public void off(){
            System.out.println("fan is off");
        }
        public static void main(String[] args){
            fan ob=new celling_fan();
            ob.on();
            ob.off();
            ob.display();
        }
    }
