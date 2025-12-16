import java.util.Scanner;
public class Permenentswap{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number 1 and 2:");
            int a= sc.nextInt();
            int b=sc.nextInt();

            a=a+b;
            b=a-b;
            a=a-b;
            {
                System.out.println("Number 1:"+a);
                System.out.println("Number 2:"+b);
            }
        }
    }

