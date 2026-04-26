import java.util.Scanner;

public class Kth_Root {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        System.out.println(Search(n, k));
    }

    private static int Search(int n, int k) {
        int start = 1;
        int end = n-1;
        int ans = 0;
        while (start<=end){
            int mid = (start+end)/2;
            if (Math.pow(mid, k) <= n){
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }
}
