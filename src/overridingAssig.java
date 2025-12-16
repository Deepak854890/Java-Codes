class p1
{
    public void Pmobile(String name,String RAM,String ROM,String Processor){
       System.out.println(name+" "+RAM+" "+ROM+" "+Processor);
    }
    }
    class M1 extends p1 {
        public void Mmobile(String name, String RAM, String ROM, String Processor) {
            System.out.println(name + " " + RAM + " " +ROM+" "+Processor);
        }
    public void Laptop(String name, String RAM, String SSD,String Processor){
        System.out.println(name+" "+RAM+" "+SSD+" "+Processor);
    }
    }
public class overridingAssig {
   public static void main(String []args) {
       M1 obj=new M1();
       obj.Mmobile("Poco M2 pro","6 GB","64 GB","Snapdragon");
       obj.Laptop("Dell","16 GB","512 GB","AMDRyzon");
    }
}
