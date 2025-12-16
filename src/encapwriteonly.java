class encap2 {
    private String name = "Deepak";
    private int age = 24;

    public String getName() {
        return name;
    }

    public int getAge()             //Setter method
    {
        return age;
    }
    public void setName(String name1) {
        name = name1;
    }

    public void setAge(int age1) {
        age = age1;
    }
}
public class encapwriteonly {
    public static void main(String[] args) {
        encap2 obj=new encap2();
        obj.setName("Sudeep");
        obj.setAge(22);
        System.out.println(obj.getName());
        System.out.println(obj.getAge());
    }
}
