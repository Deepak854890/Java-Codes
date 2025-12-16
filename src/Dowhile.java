import java.util.Scanner;
public class Dowhile{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);  //print numbers in increment order.
        int i = 1;
        do {
            System.out.println(i);
            i++;
        } while (i <= 4);
    }
    }