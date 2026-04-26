import java.util.Scanner;

public class Count_Consonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = 0;
        System.out.println(CountConsonants(s, count, 0));
    }
    private static int CountConsonants(String s, int count, int i) {
        if (i == s.length()){
            return count;
        }
        if (isConsonant(s.charAt(i))){
            count++;
        }
        return CountConsonants(s, count, i+1);
    }
    private static boolean isConsonant(char c) {
        if(!Character.isLetter(c)){
            return false;
        }

        if (c == 'a' || c== 'e' || c == 'i' || c == 'o' ||c == 'u' || c == 'A' ||c == 'E' || c == 'I' || c == 'O' || c == 'U'){
            return false;
        }
        return true;
    }
}
