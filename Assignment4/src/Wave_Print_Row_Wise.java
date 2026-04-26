import java.util.Scanner;

public class Wave_Print_Row_Wise {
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
        WavePrint(arr);
    }

    public static void WavePrint(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0){
                for (int j = 0; j < arr[0].length; j++) {
                    System.out.println(arr[i][j] + ", ");
                }
            } else{
                for (int j = arr[0].length-1; j >= 0; j--) {
                    System.out.println(arr[i][j] + ", ");
                }
            }
        }
        System.out.println("END");
    }
}
