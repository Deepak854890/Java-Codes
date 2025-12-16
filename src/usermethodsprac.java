import java.util.Scanner;
    class Emp {
        public void details(String Emp_name, int Emp_salary, int Emp_id) {
            System.out.println(Emp_name + " " + Emp_salary + " " + Emp_id);
        }
    }

    class Dept {
        public void details(String Dept_name, int Dept_id) {
            System.out.println(Dept_name + "  " + Dept_id);
        }
    }
    public class usermethodsprac {
        public static void main(String[] args) {
            Emp obj=new Emp();
            Dept obj1=new Dept();
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the Company details:");
            String Emp_name = sc.nextLine();
            int Emp_salary = sc.nextInt();
            int Emp_id = sc.nextInt();
            String Dept_name = sc.nextLine();
            int Dept_id = sc.nextInt();
            obj.details(Emp_name, Emp_salary, Emp_id);
            obj.details(Emp_name = "Deepak", Emp_salary = 24000, Emp_id = 5467);
            obj1.details(Dept_name, Dept_id);
            obj1.details(Dept_name = "technical support", Dept_id = 345);

        }
    }

