public class Factorial {
    public static void main(String[] args) {
        int n = 4;
        System.out.println(fac(n));
    }
    private static int fac(int n) {
        if (n == 0){
            return 1;
        }
        return fac(n-1)*n;   // Head Recursion
    }
}
