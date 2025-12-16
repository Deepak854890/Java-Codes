class java1 {
    public void greet() {
        System.out.println("Im a Devoloper");
    }

    public int add(int a, int b) {
        return a + b;
    }
}
    public class userdefined1 {
        public static void main(String[] args) {
            java1 obj = new java1();
            obj.greet();
            java1 obj1 = new java1();
            int r=obj1.add(2,4);
            System.out.println(r);

    }
}
