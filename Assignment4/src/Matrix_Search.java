import java.util.Scanner;

public class Matrix_Search {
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
        int target = sc.nextInt();
        Search(arr, target);
    }

    private static void Search(int[][] arr, int target) {
        int row = 0, col = arr[0].length -1;
        while (row < arr.length && col >= 0){
            if (arr[row][col] == target){
                System.out.println(1);
                return;
            } else if (arr[row][col] > target){
                col--;
            } else{
                row++;
            }
        }
        System.out.println(0);
    }
}
