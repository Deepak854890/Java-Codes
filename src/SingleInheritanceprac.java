class cat{
    String name;
    String color;
    cat(String name,String color){
        this.name=name;
        this.color=color;
    }
    public void cdetails(){
        System.out.println(name+" "+color);
    }
}
class bcat extends cat{
    int age;
    bcat(int age,String name,String color){
        super(name, color);
        this.age=age;
    }
    public void bdeatils(){
        System.out.println(name+" "+age+" "+color);
    }
}
                public class SingleInheritanceprac {
                    public static void main(String[] args) {
                     bcat obj=new bcat(2,"charlie","white");
                     obj.bdeatils();
                    }
                }