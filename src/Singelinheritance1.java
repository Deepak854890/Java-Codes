class Dog1
{
    String Color;
    Dog1(String Color)
    {
        this.Color=Color;
    }
    public void Ddetails()
    {
        System.out.println(Color);
    }
}
class Babydog extends Dog1{
    String Name;
    Babydog(String Name, String Color)
    {
        super(Color);
        this.Name=Name;
    }
    public void bdetails()
    {
        System.out.println(Name+" "+Color);
    }
}
public class Singelinheritance1{
    public  static void main(String []args)
    {
        Babydog obj=new Babydog("Sudeep","black");
        obj.bdetails();
    }
}