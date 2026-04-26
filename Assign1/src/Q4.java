import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int val = 1;
        while(row <= N){
            //star
            int col = 1;
            while(col <= star){
                System.out.print(val + "\t");
                col++;
                val++;
            }
            star++;
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
