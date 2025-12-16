import java.util.Scanner;
public class leapyear {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the year:");
        int year=sc.nextInt();
        if ((year%4==0 && year%100!=0) || (year%400==0))
        {                                                 //The year which devide by 4 and 100 and
            System.out.println("This is leap year");       // not devisible by 400 is a leapyear.
        }else{
            System.out.println("not a leap year");

        }
    }
}
