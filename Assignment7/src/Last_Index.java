import java.util.Scanner;

public class Last_Index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int M = sc.nextInt();
        LastIndex(arr, N-1, M);
    }
    private static void LastIndex(int[] arr, int i, int M) {
        if (i == 0){
            System.out.println(-1);
            return;
        }
        if (arr[i] == M){
            System.out.println(i);
            return;
        }
        LastIndex(arr, i-1, M);
    }
}
