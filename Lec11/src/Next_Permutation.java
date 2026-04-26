import java.util.Scanner;

public class Next_Permutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int[] output = Permutation(nums);
        for (int i = 0; i < n; i++) {
            System.out.print(output[i] + " ");
        }
    }
    public static int[] Permutation(int[] arr){
        int n = arr.length;
        int p = -1;
        // 1. Find p
        for (int i = n-2; i >= 0; i--) {
            if(arr[i]<arr[i+1]){
                p=i;
                break;
            }
        }
        if(p == -1){
            return Reverse(arr, 0 ,n-1);
        }
        // 1. Find q
        int q = 0;
        for (int i = n-1; i > p; i--) {
            if(arr[i]>arr[p]){
                q=i;
                break;
            }
        }
        // 1. Swap p & q
        int temp = arr[p];
        arr[p] = arr[q];
        arr[q] = temp;
        // 1. reverse p+1 to n-1
        return Reverse(arr, p+1, n-1);
    }
    public static int[] Reverse(int[] arr, int i, int j){
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return arr;
    }
}
