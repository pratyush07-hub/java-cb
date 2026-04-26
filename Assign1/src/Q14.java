import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int space = 2*N-1;
        while(row <= 2*N+1){
            int val = N;
            //star
            int col = 1;
            while(col <= star){
                System.out.print(val + " ");
                val--;
                col++;
            }
            //space
            col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            //star
            col = 1;
            if(row == N+1){
                col = 2;
                val++;
            }
            while(col <= star){
                val++;
                System.out.print(val + " ");
                col++;
            }
            //mirror
            if(row < N+1){
                star++;
                space-=2;
            }
            else{
                star--;
                space+=2;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
