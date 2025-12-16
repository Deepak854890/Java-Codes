class encap1{
    private String name="Deepak";
    private int age=24;
    public String getName()
    {
        return name;
    }
    public int getAge()             //Getter method
    {
        return age;
    }
}
public class Encapreadonly {
    public static void main(String[] args) {
        encap1 obj=new encap1();
        System.out.println(obj.getName());
        System.out.println(obj.getAge());

    }
}
