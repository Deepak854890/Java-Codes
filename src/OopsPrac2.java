class Car{
    String Name="Range Rover";
    long Price=12000000l;
    String Color="Black";
    String Model="2024 Top end";
    String Reg_No="KA51N7869";
}
class Bike{
    String Name="Kawasaki";
    String Color="Black and Greean";
    long Price=2200000l;
    String Model="ZX10R";
}


public class OopsPrac2 {
    public static void main(String[] args){
        Car obj=new Car();
        Bike obj2=new Bike();
        System.out.println(obj.Name+" "+obj.Reg_No+" "+obj.Color+" "+obj.Price+" "+obj.Model);
        System.out.println(obj2.Name+" "+" "+obj2.Color+" "+obj2.Price+" "+obj2.Model);
    }
}
