import java.util.Scanner;

public class Last_Occurrence_in_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int item = sc.nextInt();
        int i = n-1;
        System.out.println(Required(i, arr, item));
    }
    private static int Required(int i, int[] arr, int item) {
        if (i == -1){
            return -1;
        }
        if(arr[i] == item){
            return i;
        }
        return Required(i-1,arr, item);
    }
}
