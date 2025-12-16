import java.util.HashSet;

public class Hashset1 {
    public static void main(String[] args){
        HashSet<Integer> number=new HashSet<>();
        number.add(8);
        number.add(5);
        number.add(8);
        number.add(6);
        System.out.println(number.contains(5));
        System.out.println(number);
        number.remove(5);   //there is no index in set we should directly pass the elements.
        System.out.println(number);
        number.clear();
        System.out.println(number);
        number.isEmpty();
        System.out.println(number);
        System.out.println(number.iterator());
    }
}
