class Bank{
    public void HDFC(String name,String Address){
        System.out.println(name+" "+Address);
    }
    public void HDFC(String name,String Address,String IFSC)
    {
        System.out.println(name+" "+Address+" "+IFSC);
    }
}
public class overloadingPrac3 {
    public static void main(String []args) {
        Bank obj=new Bank();
        obj.HDFC("Deepak","Shantinagar Bangalore","HDFC0010357");

    }
}
