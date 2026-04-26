import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int x = 9;
        System.out.println(x);
    }

    public static class Max_Frequency_Character {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            char ch = Frequency_Character(s);
            System.out.println(ch);
        }
        private static char Frequency_Character(String s) {
            char ch = 'z';
            int maxCount = 0;
            for (int i = 0; i < s.length(); i++) {
                int count = 0;
                for (int j = 0; j < s.length(); j++) {
                    if (s.charAt(i) == s.charAt(j)){
                        count++;
                    }
                }
                if (maxCount < count){
                    ch = s.charAt(i);
                    maxCount = count;
                }
            }
            return ch;
        }
    }
}