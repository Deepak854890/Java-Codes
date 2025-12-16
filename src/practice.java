import java.util.Scanner;
public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the a:");
        int a=sc.nextInt();
        System.out.println("Enter the b:");
        int b =sc.nextInt();
        if (a>b)
        {
            System.out.println("larger number is"+a);
        } else {
            System.out.println("larger number is"+b);
        }
    }
}

