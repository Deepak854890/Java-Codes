class A{
    public void demo1(){
        System.out.println("Hello world");
    }
}
class B extends A{
    public void demo2(){
        System.out.println("Hi");
    }
}
public class SingleInheritance {
    public static void main(String[] args){
        B obj=new B();
        obj.demo1();
        obj.demo2();
    }
}
