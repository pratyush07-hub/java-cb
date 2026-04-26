import java.util.Scanner;

public class Selection_Sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        SortArray(arr);
        for (int i = 0; i < N; i++) {
            System.out.println(arr[i]);
        }
    }

    private static void SortArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int smallest = i;
            for (int j = i+1; j < n; j++) {
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }
    }
}
