import java.util.Scanner;

public class Check_if_Array_is_Sorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i  = 0;
        isSorted(arr, n, i);
    }
    private static void isSorted(int[] arr, int n, int i) {
        if (i == n-1){
            System.out.println("True");
            return;
        }
        if (arr[i]>arr[i+1]){
            System.out.println("False");
            return;
        }
        isSorted(arr, n, i+1);
    }
}
