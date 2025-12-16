import java.util.Scanner;
public class Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age:");
        int age =sc.nextInt();
        if (age > 30) {
            System.out.println("eligible");
        }
        else {
            System.out.println("not eligible");
        }
    }
}
