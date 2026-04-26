import java.util.Scanner;

public class Product_of_Array_Except_Self {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int[] output = ProductArray(arr);
        for (int i = 0; i < N; i++) {
            System.out.println(output[i]);
        }
    }
    private static int[] ProductArray(int[] arr) {
        int n = arr.length;
        int[] output = new int[n];
        for (int i = 0; i < n; i++) {
            int mul = 1;
            for (int j = 0; j < n; j++) {
                if(i != j){
                    mul = mul * arr[j];
                }
            }
            arr[i] = mul;
        }
        return arr;
    }
}
