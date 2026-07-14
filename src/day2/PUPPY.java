package day2;

public class PUPPY extends Dog{
    void print(){
        System.out.println("hi from puppy class");
    }
    public static void main(String[] args){
        PUPPY ob = new PUPPY();
        ob.Sound();
        ob.bark();
        ob.print();
    }
}
