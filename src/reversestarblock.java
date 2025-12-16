public class reversestarblock {
        public static void main(String []args){
            int n=4;
            for(int i=n; i>=1; i--){
                for(int j=n;j>i;j--) {
                    System.out.print(" ");
                }
                for(int k=1;k<=i;k++){
                    if(k==1 || i==n || i==k){
                    System.out.print("*");
                }else{
                System.out.print(" ");
            }
        }System.out.println();
    }
}}
