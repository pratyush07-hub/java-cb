import java.util.Scanner;

public class Minimum_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int min = Integer.MAX_VALUE;
        System.out.println(MinimumElement(arr, min, 0));
    }
    private static int MinimumElement(int[] arr, int min, int i) {
        if (i ==  arr.length){
            return min;
        }
        if (arr[i] < min){
            min = arr[i];
        }
        return MinimumElement(arr,min, i+1);
    }
}
