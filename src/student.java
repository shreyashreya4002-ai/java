public class student {
    int id;
    String name;
    student(int i,String name){
       this.id=i;
       this.name=name;
    }
    void print(){
        System.out.println(id+" "+name);
    }
    public static void main(String[] args){
        student ob=new student(1,"Shreya");
        ob.print();
    }

}
