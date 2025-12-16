import java.util.Scanner;

public class arithmatic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a values:");
        int a=sc.nextInt();
        System.out.println("Enter b values:");
        int b=sc.nextInt();
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        System.out.println(++b);
        System.out.println(--a);

    }
}
