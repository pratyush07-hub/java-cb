import java.util.Scanner;

public class Recursion_Sum_of_Array_Elements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        int i = 0;
        System.out.println(SumOfArray(arr, sum , i));;
    }
    private static int SumOfArray(int[] arr, int sum, int i) {
        if (i == arr.length){
            return sum;
        }
        sum = sum + arr[i];
        return SumOfArray(arr, sum, i+1);
    }
}
