package day2;

class Address {
    String city;

    public Address(String city) {
        this.city = city;
    }
}

public class Employee {
    String name;
    Address a;

    public Employee(String name, Address a) {
        this.name = name;
        this.a = a;
    }

    void display() {
        System.out.println(name + " " + a.city);
    }

    public static void main(String[] args) {
        Address a = new Address("Bangalore");
        Employee ob = new Employee("Shreya", a);
        ob.display();
    }
}