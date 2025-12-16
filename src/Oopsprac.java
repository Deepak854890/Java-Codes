class CityEngineering{
    String Name="Deepak";
    long Number=8548904319l;
    String Email="deepakmestha123@gmail.com";
}
class Hometown{
    String Place="Udupi";
    String State="Karnataka";
    int Pincode=576156;

}
public class Oopsprac {
    public static void main(String []args){
      CityEngineering obj=new CityEngineering();
      Hometown obj2=new Hometown();
      System.out.println(obj.Name+" "+ obj.Number+" "+ obj.Email);
      System.out.println(obj2.Place+" "+obj2.State+" "+obj2.Pincode);
    }
}
