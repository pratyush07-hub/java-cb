import java.util.Scanner;

public class Strictly_Increasing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Increasing(arr, 0);
    }
    private static void Increasing(int[] arr, int i) {
        if (i == arr.length-1){
            System.out.println("True");
            return;
        }
        if (arr[i] >= arr[i+1]){
            System.out.println("False");
            return;
        }
        Increasing(arr, i+1);
    }
}
