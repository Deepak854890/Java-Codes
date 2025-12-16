import java.util.Scanner;

public class Turneryoperator{
        public static void main(String[]args){
            Scanner sc=new Scanner(System.in);
            System.out.println("enter a:");
            int a=sc.nextInt();
            System.out.println("enter b:");
            int b=sc.nextInt();
            int r=(a<b)?a:b;
            System.out.println(r);
            int p=(a>b)?a:b;
            System.out.println(p);
        }
    }

