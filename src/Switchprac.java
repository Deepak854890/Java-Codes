import java.util.Scanner;
public class Switchprac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Grade marks from 10 to 100:");
        int grade = sc.nextInt();
        switch (grade=0) {
            case (90):
                System.out.println("A");
                break;
            case 80:
                System.out.println("B");
                break;
            case 70:
                System.out.println("C");
                break;
            case 60:
                System.out.println("D");
                break;
            case 40:
                System.out.println("Fail");
                break;
            default:
                System.out.println("enter valid marks");
        }
    }
}
