import java.util.TreeSet;

public class Treeset1 {
    public static void main(String[] args){
        TreeSet<Integer> number=new TreeSet<>();
        number.add(7);
        number.add(8);
        number.add(4);
        number.add(9);
        System.out.println(number);
        number.remove(9);
        System.out.println(number);
        System.out.println(number.first());   //it will fetch the smallest element.
        System.out.println(number.last()); //it will fetch the largest element.
        System.out.println(number.ceiling(4)); //it will fetch all the element greater than or equal to 4.
        System.out.println(number);
        System.out.println(number.floor(6));    //it will fetch all the element smaller than or equal to 6.
        System.out.println(number);
        System.out.println(number.higher(3));
        System.out.println(number);
        System.out.println(number.lower(8));
    }
}
