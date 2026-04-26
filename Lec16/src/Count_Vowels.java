public class Count_Vowels {
    public static void main(String[] args) {
        String s = "coding";
        System.out.println(countVowels(s));
    }
    private static int countVowels(String s) {
        if (s.length() == 0){
            return 0;
        }
        char ch = s.charAt(0);
        int c = 0;
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == '0' || ch == 'u'){
            c = 1;
        }
        return c + countVowels(s.substring(1));
    }
}
