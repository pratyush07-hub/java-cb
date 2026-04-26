import java.util.Scanner;

public class Print_Array_in_Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Reverse(arr, arr.length-1);
    }
    private static void Reverse(int[] arr, int i) {
        if (i < 0){
            return;
        }
        System.out.print(arr[i] + " ");
        Reverse(arr, i-1);
    }
}
