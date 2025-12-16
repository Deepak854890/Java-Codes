class college
{
    String college_name;
    String address;
    college(String college_name,String address)
    {
        this.college_name=college_name;
        this.address=address;
    }
    public void Cdetails()
    {
       System.out.println(college_name+" "+address);
    }
}
class Department1 extends college
{
 String Dept_name;
 Department1(String Dept_name,String college_name,String address)
 {
     super(college_name,address);
     this.Dept_name=Dept_name;
 }
 public void Ddetails()
 {
     System.out.println(Dept_name+" "+college_name+" "+address);
 }
}
public class singleinheritanceprac1 {
    public static void main(String[] args)
    {
        Department1 obj=new Department1("CSE","City Engineering college","Near Doddakalsandra");
        obj.Ddetails();
    }
}
