import java.util.Scanner;

public class Practicecountnumber {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the numbers:");
        int num=sc.nextInt();
        int n=num;
        int count=0;
        while(num!=0){
            num=num/10;
            count++;
        }
        System.out.println(count);

    }
}
