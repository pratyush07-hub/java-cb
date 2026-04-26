import java.util.Scanner;

public class Insertion_Sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Sort(arr);
        for (int i = 0; i < N; i++) {
            System.out.print(arr[i] + " ");;
        }
    }

    private static void Sort(int[] arr) {
        int n = arr.length;
        int key = 0;
        for (int i = 1; i < n; i++) {
            int j = i-1;
            key = arr[i];
            while(j>=0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }
}
