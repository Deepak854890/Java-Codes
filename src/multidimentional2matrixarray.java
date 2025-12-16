import java.awt.desktop.SystemEventListener;
import java.util.Scanner;

public class multidimentional2matrixarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first array");
        int R1 = sc.nextInt();
        int C1 = sc.nextInt();
        int[][] Array1 = new int[R1][C1];
        System.out.println("Enter the second array");
        int R2 = sc.nextInt();
        int C2 = sc.nextInt();
        int[][] Array2 = new int[R2][C2];
        int[][] C = new int[R1][C2];
        System.out.println("Enter the Elements of an array");
        for (int i = 0; i < R1; i++) {
            for (int j = 0; j < C1; j++) {
                Array1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the Elements of an array");
        for (int i = 0; i < R2; i++) {
            for (int j = 0; j < C2; j++) {
                Array2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Addition of 2 matrix");
        for (int i = 0; i < R1; i++) {
            for (int j = 0; j < C1; j++) {
                C[i][j] = Array1[i][j] + Array2[i][j];
            }
        }
        for (int i = 0; i < R1; i++) {
            for (int j = 0; j < C1; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}