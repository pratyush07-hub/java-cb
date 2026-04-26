public class Pattern19 {
    public static void main(String[] args) {
        int row = 1;
        int n = 7;
        int star = n/2+1;
        int space = -1;
        while(row <= n){
            //star
            int col = 1;
            if(row == 1){
                col = 2;
            }
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            //space
            col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            //star
            col =1;
            if(row == n){
                col = 2;
            }
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            //mirror
            if(row < (n/2)+1){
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
