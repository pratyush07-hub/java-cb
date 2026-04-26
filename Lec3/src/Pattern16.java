public class Pattern16 {
    public static void main(String[] args) {
        int row = 1;
        int n = 5;
        int star = n;
        int space = n-1;
        while(row <= 2*n-1){
            //space
            int col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            //star
            col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            //mirror
            if(row < n){
                star--;
                space--;
            }
            else{
                star++;
                space++;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
