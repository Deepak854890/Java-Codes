class Calc {
    public int calc1(int p, int r) {
        return p * r / 100;
    }

    public int calc1(int p, int r, int t) {
        return p * r * t / 10;
    }
}
    public class overloadingAssign {
        public static void main(String []args) {
            Calc obj=new Calc();
            System.out.println("First OUTPUT:"+obj.calc1(8,8));
            System.out.println("Second OUTPUT:"+obj.calc1(8,9,8));
        }
    }
