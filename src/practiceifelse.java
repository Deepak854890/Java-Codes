import java.util.Scanner;
public class practiceifelse {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Marks:");
        int m=sc.nextInt();
        if(m>90) {
            System.out.println("A");
        }else if(m>80) {
            System.out.println("B");
        }else if(m>70) {
            System.out.println("c");
        }else if(m>60) {
            System.out.println("D");
        }else{
            System.out.println("fail");

        }

    }
}