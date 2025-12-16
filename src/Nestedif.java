import java.util.Scanner;
public class Nestedif {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the First number:");
        int a=sc.nextInt();
        System.out.println("Enter the Second number:");
        int b=sc.nextInt();
        System.out.println("Enter the Third number:");  //more than two if and else
        int c=sc.nextInt();
        if(a>b) {
            System.out.println(a + "is large");
        }if(a>c) {
            System.out.println(a + "is large");
        }if(b>a) {
            System.out.println(b + "is large");
        }if(b>c) {
            System.out.println(b + "is large");
        }else{
            System.out.println(c + "is large");

        }

    }
}
