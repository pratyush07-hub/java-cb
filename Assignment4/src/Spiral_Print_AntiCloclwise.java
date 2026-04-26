import java.util.Scanner;

public class Spiral_Print_AntiCloclwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] arr = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        SpiralPrint(arr);
    }

    private static void SpiralPrint(int[][] arr) {
        int minRow = 0, minCol = 0, maxRow = arr.length-1, maxCol = arr[0].length-1;
        while (minRow <= maxRow && minCol <= maxCol){
            //Bottom traversal
            if (minRow <= maxRow){
                for (int i = minRow; i <= maxRow; i++) {
                    System.out.print(arr[i][minCol] + ", ");
                }
                minCol++;
            }
            for (int j = minCol; j <= maxCol; j++) {
                System.out.print(arr[maxRow][j] + ", ");
            }
            maxRow--;
            for (int i = maxRow; i >= minRow; i--) {
                System.out.print(arr[i][maxCol] + ", ");
            }
            maxCol--;
            // Left Traversal
            if (minCol <= maxCol){
                for (int j = maxCol; j >= minCol; j--) {
                    System.out.print(arr[minRow][j] + ", ");
                }
                minRow++;
            }
        }
        System.out.println("END");
    }
}
