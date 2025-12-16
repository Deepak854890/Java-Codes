class Aa
{
  public void Demo1(){
          System.out.println("Grand parent");
      }
  }
class Ba extends Aa
{
    public void Demo2()
{
    System.out.println("parent");
}
}
class Ca extends Ba
{
    public void Demo3()
    {
        System.out.println("child");
    }
}
public class multipleinheritance {
    public static void main(String []args) {
        Ca obj=new Ca();
        obj.Demo1();
        obj.Demo2();
        obj.Demo3();

    }
}
