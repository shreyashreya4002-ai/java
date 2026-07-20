package day5;

class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        next = null;
    }
}
public class SingleLinkedList {
    Node head;
    SingleLinkedList() {
        head = null;
    }
    void insert_at_end(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newnode;
    }
    void insert_at_beg(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    void delete_at_end() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }
    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();
        list.insert_at_end(10);
        list.insert_at_end(20);
        list.insert_at_end(30);
        list.insert_at_end(40);
        list.insert_at_beg(4);
        list.delete_at_end();
        list.display();
    }
}