interface hieParent {
    void greater(int paraA,int paraB);

    void lesser(int paraC, int paraD);
}
interface child1 extends hieParent {
    @Override
    void greater(int paraA, int paraB);
}

interface child2 extends hieParent{
    @Override
    void lesser(int paraC, int paraD);
}

class Mclass implements child1, child2 {
    @Override
    public void greater(int paraA, int paraB) {
        System.out.println(paraA > paraB);
    }

    @Override
    public void lesser(int paraC, int paraD) {
        System.out.println(paraC < paraD);
    }
}
public class hierarchicalinterface {
    public static void main(String[] args) {
        Mclass obj =new Mclass();
        obj.greater(45,50);
        obj.lesser(45,50);
    }
}