interface A4{
    default int Demo8(int a,int b,int c){
        return a+b+c;
    }
    static void Demo9(){
        System.out.println("Hello good morning");
    }
}
class Demo6 implements A4{
}
public class interface3 {
    public static void main(String []args) {
        Demo6 obj=new Demo6();
        A4.Demo9();
        System.out.println(obj.Demo8(7,8,9));
    }
}

