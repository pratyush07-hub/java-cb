import java.util.Scanner;

public class Print_All_Indices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int i  = 0;
        PrintIndices(arr, target, i);
    }
    private static void PrintIndices(int[] arr, int target, int i) {
        if (i == arr.length){
            return;
        }
        if (target == arr[i]){
            System.out.print(i + " ");
        }
        PrintIndices(arr, target, i+1);
    }
}
