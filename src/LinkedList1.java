import java.util.*;
public class LinkedList1 {
    public static void main(String[] args) {
        LinkedList<String> Animal=new LinkedList<>();
        Animal.add("Lion");
        Animal.add(1,"Tiger");
        Animal.add(2,"Monkey");
        Animal.add(3,"Snake");
        Animal.addFirst("Elephant");
        Animal.addLast("Fox");
        System.out.println(Animal);

        Animal.indexOf("Lion");
        System.out.println(Animal.peek());  //Showing the first element
        System.out.println(Animal.poll());  //Removing the First element
        System.out.println(Animal);    }
}
