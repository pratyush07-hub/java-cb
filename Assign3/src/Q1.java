import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Sort(arr, N);
        for (int i = 0; i < N; i++) {
            System.out.println(arr[i]);
        }
    }
    public static int[] Sort(int[] arr,int N){
        int start = 0;
        int end = N-1;
        for (int i = 0; i < N; i++) {
            if(arr[i] == 0){
                int temp = arr[i];
                arr[i] = arr[start];
                arr[start] = temp;
                start++;
            }
            if(arr[i] == 1){
                int temp = arr[i];
                arr[i] = arr[end];
                arr[end] = temp;
                end--;
            }
        }
        return arr;
    }
}
