public class Print_Inc {
    public static void main(String[] args) {   // Stack grow me answer de raha hai
        int n = 5;
        PI(n);
    }
    private static void PI(int n) {
        if (n == 0){
            return;
        }
        PI(n-1);
        System.out.println(n);
    }
}
