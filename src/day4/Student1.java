package day4;


import java.util.ArrayList;

class  Student{
    String name;
    int age;
    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }
        }
public class Student1 {
    public static void main(String[] args){
        ArrayList<Student>details=new ArrayList<>();
        details.add(new Student("Shreya",25));
        details.add(new Student("a",40));
        System.out.println(details.get(1).name);
    }
}
