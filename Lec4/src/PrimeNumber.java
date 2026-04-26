import com.sun.security.jgss.GSSUtil;

public class PrimeNumber {
    public static void main(String[] args) {
        int n = 6;
        int c = 0;
        for (int i = 2; i < n; i++) {
            if(n % i == 0){
                c++;
            }
        }
        if(c >= 1){
            System.out.println("Not Prime");
            System.out.println(c);
        }
        else{
            System.out.println("Prime");
        }
    }
}
