import java.util.Scanner;

public class Subset_problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        System.out.println("\n" + Subset(arr, 0, target, 0, ""));
    }
    private static int Subset(int[] arr, int i, int target, int sum, String ans) {
        if (i == arr.length){
            if (sum == target){
                System.out.print(ans + "  ");
                return 1;
            }
            return 0;
        }
        int x  = 0;
        if (sum < target){
            x = Subset(arr, i+1, target, sum + arr[i], ans + arr[i] + " ");
        }
        int y = Subset(arr, i+1, target, sum, ans);
        return x+y;
    }
}
