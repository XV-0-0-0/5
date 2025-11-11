public class Task_3 {
    public static void main(String[] args) {
        int[][] matrix = new int[10][10];
        int Sum = 0;
        for (int x = 0; x < matrix.length; x++) {
            matrix[x][x] = x;
            Sum += x;
        }

        for (int x = 0; x < matrix.length; x++) {
            for (int y = 0; y < matrix[x].length; y++) {
                System.out.print(matrix[x][y] + " ");
            }
            System.out.println();
        }

        System.out.println("Sum = " + Sum);

    }
}
