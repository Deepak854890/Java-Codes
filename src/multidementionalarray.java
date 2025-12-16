public class multidementionalarray {
    public static void main(String[] args) {
        int array[][] = {
                {2, 3, 5},
                {3, 5, 6},
                {3, 6, 8}
        };
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }
}
