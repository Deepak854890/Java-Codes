import java.util.PriorityQueue;
import java.util.*;      //If we don't know the import just add '*'.
public class PriorityQueue1 {
    public static void main(String[] args) {
        PriorityQueue<String> names=new PriorityQueue<>();
        PriorityQueue<Integer> names1=new PriorityQueue<>();
        names1.offer(4);
        names1.offer(8);
        names1.offer(9);
        System.out.println(names1);
        System.out.println(names1.poll());

        names.offer("Deepak");
        names.offer("Sudeep");
        names.offer("Karthik");
        System.out.println(names);
        names.poll();
        System.out.println(names);

    }
}
