import org.w3c.dom.ls.LSOutput;

abstract class Demo3{
    String name;
    int age;
    Demo3(String name,int age){
        this.name=name;
        this.age=age;
    }
}
class Demo4 extends Demo3{
    String name;
    int age;
    Demo4(String name,int age) {
        this.name=name;
        this.age=age;
        super(name,age);
    }

    void display(){
        System.out.println(name+" "+age);
    }
}
public class abstractprac {
    public static void main() {
        Demo4 obj=new Demo4("Deepak",24);
        obj.display();
    }
}
