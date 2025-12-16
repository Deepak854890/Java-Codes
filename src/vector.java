import java.util.Vector;

public class vector {
    public static void main(String[] args){
        Vector<String> Cars=new Vector<>();
        Vector<Integer> Cars1=new Vector<>();
        Cars.add("Benz");
        Cars.add("BMW");
        Cars.addFirst("Audi");
        Cars.addLast("KIA");
        System.out.println(Cars);
        Cars.remove("KIA");
        System.out.println(Cars);


    }
}
