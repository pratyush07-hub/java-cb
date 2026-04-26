import java.util.Scanner;

public class First_Index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int M = sc.nextInt();
        FirstIndex(arr, 0, M);
    }
    private static void FirstIndex(int[] arr, int i, int M) {
        if (i == arr.length){
            System.out.println(-1);
            return;
        }
        if (arr[i] == M){
            System.out.println(i);
            return;
        }
        FirstIndex(arr, i+1, M);
    }
}
