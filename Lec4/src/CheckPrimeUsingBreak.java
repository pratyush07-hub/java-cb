public class CheckPrimeUsingBreak {
    public static void main(String[] args) {
        int n = 6;
        int c = 0;
        for (int i = 2; i < n; i++) {
            if(n % i == 0){
                c++;
                break;   // jis loop ke andar rahenge uss loop se bahar aa jayenge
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
