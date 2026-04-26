import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 2*N+1;
        int space = 0;
        int val = N;
        while(row <= 2*N+1){
            //space
            int col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            //star
            int p = val;
            col = 1;
            while(col <= star){
                System.out.print(p + " ");
                if(col < star/2+1){
                    p--;
                }
                else{
                    p++;
                }
                col++;
            }
            if(row < N+1){
                star-=2;
                space++;
                val--;
            }
            else{
                star+=2;
                space--;
                val++;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
