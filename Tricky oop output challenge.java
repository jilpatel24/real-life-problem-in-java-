class Parent{
    int x = 10;
    void show(){
        System.out.println("Parent");
    }
}
class child extends Parent{
    int x = 20;
    @Override
    void show(){
     System.out.println("Child");
    }
}
class Child_two extends child{
     int x=30;
     
    @Override
    void show(){
     System.out.println("Child 2");
    }
}
public class Main{
    public static void main(String[] args) {
        Parent p = new child();
        System.out.println(p.x);
        p.show();
        child c = new Child_two();
        System.out.println(c.x);
        c.show();
    }
}
