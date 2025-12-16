interface A1
{
    void greet();
}
class B1 implements A1 {
    public void greet()
    {
        System.out.println("Hello World");
    }
}
public class Interface {
    public static void main(String[] args){
        B1 obj=new B1();
        obj.greet();
    }
}
