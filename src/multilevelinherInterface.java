interface gparent{
    void add(int a,int b);
}
interface parent1 extends gparent{
    void name(String name);                 //multilevel means 2 parents one child.
}
class Demo8 implements parent1 {
    public void add(int a, int b) {
        System.out.println(a + b);
    }

    public void name(String name) {
        System.out.println(name);
    }
}
public class multilevelinherInterface {
    public static void main(String[] args) {
        Demo8 obj=new Demo8();
        obj.add(6,9);
        obj.name("Deepak");
    }
}
