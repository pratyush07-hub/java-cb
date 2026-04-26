public class Continue {
    public static void main(String[] args) {
        int n = 9;
        for (int i = 1; i <= n; i++) {
            if(i == 5){
                continue;  // 5 skip ho jaayega
            }
                System.out.print(i + " ");
        }
    }
}
