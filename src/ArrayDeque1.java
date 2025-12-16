import java.util.ArrayDeque;
import java.util.*;  //If we don't know the import just add '*'.
public class ArrayDeque1 {
    public static void main(String[] args) {
        ArrayDeque<Integer> names1=new ArrayDeque<>();
        names1.offer(4);
        names1.offer(8);
        names1.offer(9);
        System.out.println(names1);
        System.out.println(names1.poll());
        names1.push(8);
        names1.push(9);
        System.out.println(names1);
        System.out.println(names1.size());
        System.out.println(names1.peek());
        names1.offerFirst(7);
        System.out.println(names1);
        names1.offerLast(8);
        System.out.println(names1);
        System.out.println(names1.pollFirst());
        System.out.println(names1.pollLast());
        System.out.println(names1);
    }
}
