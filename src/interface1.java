interface A3
{
    int a=45;
    static int b=56;
    final int c=67;
}
class Demo5 implements A3{

}

public class interface1 {
        public static void main(String[] args){
            Demo5 obj=new Demo5();
            System.out.println(obj.a);
            //System.out.println(A3.a);
            System.out.println(A3.b);       //Static keyword does not need obj.
            System.out.println(obj.c);
            //System.out.println(A3.c);
        }
    }

