import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int space = N/2;
        while(row <= N){
            //space
            int col = 1;
            while(col <= space){
                System.out.print("\t");
                col++;
            }
            //star
            col = 1;
            while(col <= star){
                System.out.print("*" + "\t");
                col++;
            }
            //mirror
            if(row < N/2+1){
                space--;
                star+=2;
            }
            else{
                space++;
                star-=2;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
