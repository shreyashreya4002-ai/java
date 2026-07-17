package day4;

public class Example {
    public static void main(String[] args){
        int a=9;
        int b=0;
        try{
            System.out.println(a/b);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
            int arr[]={1,2,3,4};
            System.out.println(arr[9]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("always exception");
        }
        System.out.println("hi");
    }
}
