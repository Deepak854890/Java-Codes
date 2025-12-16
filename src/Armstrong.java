import java.util.Scanner;
public class Armstrong {
        public static void main(String []args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number:");
            int num=sc.nextInt();
            int n=num;
            int r=0;                   //example: if we give number 153 then it will root by 3 like
            while(num!=0){              // 1^3+5^3+3^3=answer is 153 same as the input then its a armstrong number.
                int a=num%10;
                r=r+a*a*a;
                num=num/10;
            }
            if(r==n){
                System.out.println(n+" is a Armstrong number");
            }
            else
            {
                System.out.println(n+" is not a Armstrong number");
            }
        }
    }

