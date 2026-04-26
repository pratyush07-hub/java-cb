public class Reverse_Words {
    public static void main(String[] args) {
        String s = "    the sky is  blue    ";
        s = s.trim();   // aage piche space giyooo
        String[] srr = s.split(" +");   // for space repetition usse +
        String ans = "";
        for (int i = srr.length-1; i>=0; i--) {
            ans = ans + srr[i] + " ";
        }
        System.out.println(ans);
    }
}
