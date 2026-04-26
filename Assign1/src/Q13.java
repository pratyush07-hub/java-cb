import java.util.Scanner;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        while(row <= N){
            //star
            int val = 1;
            int col = 1;
            while(col <= star){
                System.out.print(val + "\t");
                val = val * (row-col) /col;
                col++;
            }
            star++;
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
