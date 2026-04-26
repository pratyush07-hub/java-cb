import java.util.Scanner;

public class Can_You_Read_This {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Read(s);
    }
    private static void Read(String s) {
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i == s.length()-1){
                for (int j = k; j <= i; j++) {
                    System.out.print(s.charAt(j));
                }
                return;
            }
            if (Character.isUpperCase(s.charAt(i+1))){
                for (int j = k; j <= i; j++) {
                    System.out.print(s.charAt(j));
                }
                System.out.println();
                k = i+1;
            }
        }
    }
}
