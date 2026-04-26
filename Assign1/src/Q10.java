import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = N;
        int space = -1;
        while(row <= 2*N-1){
            //star
            int col = 1;
            if(row == 1 || row == 2*N-1){
                col = 2;
            }
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            //mirror
            if(row < N){
                star--;
                space+=2;
            }
            else{
                star++;
                space-=2;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
