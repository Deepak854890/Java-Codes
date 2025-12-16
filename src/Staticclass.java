class outer8 {
    static class inner8
    {
        void demo12()
        {
            System.out.println("Static Nested Class");
        }
    }
}
public class Staticclass {
    static void main(String[] args) {
        outer8.inner8 obj=new outer8.inner8();
        obj.demo12();
    }
}
