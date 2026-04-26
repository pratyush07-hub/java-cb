import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int space = N+1;
        while(row <= N){
            int val = 1;
            //star
            int col = 1;
            while(col <= star){
                System.out.print(val + " ");
                val++;
                col++;
            }
            //space
            col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            col = 1;
            if(row == N){
                col = 2;
                val--;
            }
            while(col <= star){
                val--;
                System.out.print(val + " ");
                col++;
            }
            star++;
            space-=2;
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
