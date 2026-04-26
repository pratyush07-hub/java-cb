import java.util.Scanner;

public class Patternrhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int row = 1;
        int star = 1;
        int space = n-1;
        int val = 1;
        while(row <= 2*n-1){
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
                if(col < star/2 +1){
                    p++;
                }
                else{
                    p--;
                }
                col++;
            }
            //mirror
            if(row < n){
                star+=2;
                space--;
                val++;
            }
            else{
                star-=2;
                space++;
                val--;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
