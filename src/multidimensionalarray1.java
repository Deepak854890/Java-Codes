import java.util.Scanner;

public class multidimensionalarray1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Rows and Coloumns:");
        int R = sc.nextInt();
        int C = sc.nextInt();
        int[][] array1 = new int[R][C];
        System.out.println("Enter the Elements of an array:");
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                array1[i][j] = sc.nextInt();
            }
        }
            for (int i = 0; i < R; i++) {
                for (int j = 0; j <C; j++) {
                    System.out.print(array1[i][j]);
                }
                System.out.println();
        }
    }
}

