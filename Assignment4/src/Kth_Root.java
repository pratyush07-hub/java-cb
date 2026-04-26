import java.util.Scanner;

public class Kth_Root {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long q =sc.nextLong();
        while(q-->0){
            long n = sc.nextLong();
            long k =sc.nextLong();
            long ans = KthRoot(n, k);
            System.out.print(ans);
        }
    }

    private static long KthRoot(long n, long k) {
        long start = 0;
        long end = (long) Math.pow(n, 1.0/k) + 2;   // we can minimize the search space
        long ans = 0;
        while (start<=end){
            long mid = (end-start)/2 + start;
            long power = (long) Math.pow(mid, k);
            if (power == n){
                return mid;
            }
            else if (power < n){
                ans = mid;
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return ans;
    }
}
