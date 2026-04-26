import java.util.Scanner;

public class Alex_Goes_Shopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++){
            int A = sc.nextInt();
            int K = sc.nextInt();
            GoesShopping(arr, A, K);
        }
    }
    private static void GoesShopping(int[] arr, int a, int k) {
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if(a % arr[i] == 0){
                count++;
            }
        }
        if(count >= k){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
