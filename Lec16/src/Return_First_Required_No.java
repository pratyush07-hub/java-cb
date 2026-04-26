import java.util.Scanner;

public class Return_First_Required_No {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int item = sc.nextInt();
        System.out.println(Required(0,arr, item));
    }
    private static int Required(int i, int[] arr, int item) {
        if (i == arr.length){
            return -1;
        }
        if(arr[i] == item){
            return i;
        }
        return Required(i+1,arr, item);
    }
}
