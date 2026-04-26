import java.util.Scanner;

public class Row_Wise_Sort_Matrix {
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
        int[][] brr  = SortMatrix(arr);
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    private static int[][] SortMatrix(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            int key = 0;
            for (int turn = 1; turn < arr[0].length; turn++) {
                key = arr[i][turn];
                int j = turn-1;
                while (j >= 0 && key<arr[i][j]){
                    arr[i][j+1] = arr[i][j];
                    j--;
                }
                arr[i][j+1] = key;
            }
        }
        return arr;
    }
}
