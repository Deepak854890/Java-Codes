import java.util.LinkedHashSet;

public class LinkedHashset1 {
    public static void main(String[] args){
        LinkedHashSet<Integer> number=new LinkedHashSet<>();
        number.add(7);
        number.add(8);
        number.add(4);
        number.add(9);
        System.out.println(number);
        number.remove(9);
        System.out.println(number);
        System.out.println(number.removeFirst());
        System.out.println(number.removeLast());
        System.out.println(number.contains(4));
        System.out.println(number);
        System.out.println(number.getFirst());
        System.out.println(number.getLast());
        System.out.println(number);
        System.out.println(number.isEmpty());
        System.out.println(number);
        System.out.println(number.iterator());
    }
}
