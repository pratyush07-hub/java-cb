import java.util.Scanner;

public class Maximum_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        System.out.println(MaximumElement(arr, max, 0));
    }
    private static int MaximumElement(int[] arr, int max, int i) {
        if (i ==  arr.length){
            return max;
        }
        if (arr[i] > max){
            max = arr[i];
        }
        return MaximumElement(arr,max, i+1);
    }
}
