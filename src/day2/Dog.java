package day2;

public class Dog extends Animals{
    void bark(){
        System.out.println("dog barks");
    }
    public static void main(String[] args){
        Dog d=new Dog();
        d.bark();
        // d.Sound();
    }

}

