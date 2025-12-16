class java3
{
    public int add(int a)
    {

        return(a*a);
    }
    public int add(int a,int b)
    {
        return(a*b);
    }
    public double add(double n)
    {
        return 3.142 * n * n;
    }
    }

public class overloadingPrac {
    public static void main() {
        java3 obj=new java3();
        System.out.println("output of all 1:"+obj.add(2));
        System.out.println("output of all 2:"+obj.add(2,3));
        System.out.println("output of all 3:"+obj.add(7.));
    }
}
