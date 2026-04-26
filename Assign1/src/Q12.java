import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int space1 = N-1;
        int space2 = -1;
        int val = 1;
        while(row <= N){
            //space1
            int col = 1;
            while(col <= space1){
                System.out.print("  ");
                col++;
            }
            //star
            col = 1;
            while(col <= star){
                System.out.print(val + " ");
                if(val > 1){
                    val--;
                }
                col++;
            }
            //space2
            col = 1;
            while(col <= space2){
                System.out.print("  ");
                col++;
            }
            //star
            col = 1;
            if(row == 1 || row == N){
                col = 2;
            }
            while(col <= star){
                System.out.print(val + " ");
                if(val < star){
                    val++;
                }
                col++;
            }
            //mirror
            if(row < N/2+1){
                star++;
                space1-=2;
                space2+=2;
                val++;
            }
            else{
                star--;
                space1+=2;
                space2-=2;
                val--;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
