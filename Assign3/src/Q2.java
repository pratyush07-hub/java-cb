import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            String num = sc.next();
            System.out.println(decimalNo(num));
        }
    }
    public static int decimalNo(String n){
        int sum = 0;
        int i = 0;
        for (int j = n.length()-1; j >=0; j--) {
            sum += (int)((n.charAt(i) - '0') * Math.pow(2, i));
        }
        return sum;
    }
}
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int N = sc.nextInt();
//
//        for (int i = 0; i < N; i++) {
//            String bin = sc.next();   // read as string
//            int decimal = 0;
//
//            for (int j = 0; j < bin.length(); j++) {
//                decimal = decimal * 2 + (bin.charAt(j) - '0');
//            }
//
//            System.out.println(decimal);
//        }
//    }
//}