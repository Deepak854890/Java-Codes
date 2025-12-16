abstract class method1{
   abstract void person(String name,int age);
}
class method2 extends method1{
    void person(String name,int age){
        System.out.println(name+" "+age);
    }
}
public class AbstractMethod {
    public static void main() {
        method2 obj=new method2();
        obj.person("Deepak",24);
    }
}
