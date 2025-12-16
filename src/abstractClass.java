abstract class A2{
    abstract void display();
    abstract void show();
}
class B3 extends A2{
    void display(){
        System.out.println("Deepak");
    }
    void show(){
        System.out.println("Mestha");
    }
}
public class abstractClass {
      static void main(String []args) {
         B3 obj=new B3();
         obj.display();
         obj.show();
    }
}
