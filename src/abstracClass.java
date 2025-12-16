abstract class Demo{
    abstract void display();
}
class Demo1 extends Demo{
    void display(){
        System.out.println("Abstract method");
    }
}
public class abstracClass {
    public static void main(String []args) {
        Demo1 obj=new Demo1();
        obj.display();
    }
}
