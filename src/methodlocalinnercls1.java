class outer2
{
    void Demo4()
    {                             //inside method, we took another class
        class inner2
        {
            void Demo5()
            {
                System.out.println("Method Local Inner Class");
            }
        }
        inner2 obj1=new inner2();  //created object for inner class
        obj1.Demo5();
    }
}
public class methodlocalinnercls1
{
    public static void main(String[] args)
    {
        outer2 obj=new outer2();
        obj.Demo4();
    }
}
