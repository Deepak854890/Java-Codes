abstract class demo5{
    abstract void add(int a,int b);
    }
public class Anonymousclass {
    public static void main(String[] args) {
        demo5 obj = new demo5() {
            void add(int a, int b) {

                System.out.println(a + b);
            }
        };
        obj.add(7, 8);
    }
}


