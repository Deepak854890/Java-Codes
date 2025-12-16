class Vehicle {
    String color;

    Vehicle(String color) {
    this.color=color;
}
    public void cdetails(){
        System.out.println(color);
    }
}
class Car1 extends Vehicle
{
    String RegisterNo;
    double price;
    Car1(String RegisterNo,double price,String color){
        super(color);
        this.RegisterNo=RegisterNo;
        this.price=price;
    }
    public void Cdetails()
    {
        System.out.println(RegisterNo+" "+price+" "+color);
    }
}
class Bike1 extends Car1
{
    String name;
    Bike1(String name,String RegisterNo,double price,String color) {
        this.name = name;
        super(RegisterNo,price,color);

    }
    public void Bdetails()
    {
        System.out.println(name+" "+color+" "+RegisterNo+" "+price);
    }
}
public class multipleinheritanceprac {
    public static void main(String[]args){
        Bike1 obj=new Bike1("Ducati","ka41ey675",34556,"black");

        obj.Bdetails();
    }
}
