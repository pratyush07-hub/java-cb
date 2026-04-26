import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = N;
        int space = N-1;
        while(row <= N){
            //space
            int col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            col = 1;
            while(col <= star){
                if(col == 1 || col == N || row == 1 || row == N){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
                col++;
            }
            space--;
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
