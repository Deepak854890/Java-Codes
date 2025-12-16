class Employee{
    String Emp_name="Deepak";
    int Emp_id=26315;
    int Emp_salary=30000;
}
class Department{
    String Dep_name="Technical Support";
    int Dep_id= 35678;
}
public class OopsAssessment2 {
    public static void main(String [] args){
        Employee obj=new Employee();
        Department obj1=new Department();
        System.out.println("Emp_Name:"+obj.Emp_name+" "+"Emp_Id:"+obj.Emp_id+" "+"Employee_Salary:"+obj.Emp_salary);
        System.out.println("Dep_Name:"+obj1.Dep_name+" "+"Dep_Id:"+obj1.Dep_id);
    }
}
