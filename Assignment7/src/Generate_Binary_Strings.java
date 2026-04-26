import java.util.Scanner;

public class Generate_Binary_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-->0){
            String ques = sc.nextLine();
            Generate_Binary(ques, 0, "");
        }
    }
    private static void Generate_Binary(String ques, int i, String ans) {
        if (i == ques.length()){
            System.out.print(ans + " ");
            return;
        }
        if (ques.charAt(i) == '?'){
            Generate_Binary(ques, i+1, ans + '0');
            Generate_Binary(ques, i+1, ans + '1');
        }
        else{
            Generate_Binary(ques, i+1, ans + ques.charAt(i));
        }
    }
}
