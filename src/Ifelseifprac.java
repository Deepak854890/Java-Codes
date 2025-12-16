import java.util.Scanner;
public class Ifelseifprac {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the First number:");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        System.out.println("Enter the third number:"); //print the larger number.
        int c=sc.nextInt();
        if(a>b && a>c) {
            System.out.println("A is larger number");
        }else if(b>a && b>c) {
            System.out.println("B is larger number");
        }else {
            System.out.println("c is larger number");

        }

    }
}
