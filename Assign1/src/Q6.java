import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // N = 3
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int space = N-1;
        int val = 1;
        while(row <= 2*N-1){
            //space
            int col = 1;
            while(col <= space){
                System.out.print("\t");
                col++;
            }
            //star
            col = 1;
            int p = val;
            while(col <= star){
                System.out.print(p + "\t");
                if(col < star/2+1){
                    p++;
                }
                else{
                    p--;
                }
                col++;
            }
            //mirror
            if(row < N){
                space--;
                star+=2;
                val++;
            }
            else{
                space++;
                star-=2;
                val--;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
