public class Fibonacci {
    public static void main(String[] args) {
        int n = 6;
        System.out.println(Fibonacci_Nth(n));
    }
    private static int Fibonacci_Nth(int n) {
        if (n == 0 || n == 1){
            return n;
        }
        int f1 = Fibonacci_Nth(n-1);
        int f2 = Fibonacci_Nth(n-2);
        return f1 + f2;
    }
}
