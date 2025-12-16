import java.util.Scanner;
public class Swapping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter the Age 1 and Age 2:");
            int a = sc.nextInt();
            int b = sc.nextInt();

            int temp=a;
            a=b;
            b=temp;
            System.out.println("Age 1:"+a);
            System.out.println("Age 2:"+b);
        }
    }
