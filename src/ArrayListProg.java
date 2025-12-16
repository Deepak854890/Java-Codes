import java.util.ArrayList;
import java.util.*;                 //if we don't know which import method to add then just use '*'
public class ArrayListProg {
    public static void main(String[]args){
        List<String> Fruits=new ArrayList<>();

        Fruits.add("Apple");
        Fruits.add("Mango");
        Fruits.add("Banana");
        System.out.println(Fruits);

        Fruits.add(1,"Grapes");
        System.out.println(Fruits);
        System.out.println(Fruits.size());       //to check the size of an array

        Fruits.remove("Mango");              //to remove an element from an array
        System.out.println(Fruits);

        System.out.println(Fruits.get(1));

        System.out.println(Fruits.contains("Banana"));  //to check whether it's exists or not

        System.out.println(Fruits.isEmpty());     //to check array is empty or not

        Fruits.addFirst("Strawberry");
        Fruits.addLast("kivi");
        System.out.println(Fruits);
    }
}
