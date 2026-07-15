package day3;

public class Student {
    static{
        System.out.println("static block executed");
    }
    static String college="BIET";
    static void display(){
        System.out.println(college);
    }
    public static void main(String[] args){
        display();
    }

}
