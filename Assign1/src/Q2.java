import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int space = N-1;
        while(row <= N){
            int val = row;
            //space
            int col = 1;
            while(col <= space){
                System.out.print("\t");
                col++;
            }
            //star
            col = 1;
            while(col <= star){
                System.out.print(val + "\t");
                if(col < star/2+1){
                    val++;
                }
                else{
                    val--;
                }
                col++;
            }
            space--;
            star+=2;
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
