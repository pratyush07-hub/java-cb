public class Pattern13 {
    public static void main(String[] args) {
        int n = 5;
        int row = 1;
        int star = 1;
        while(row <= 2*n-1){
            //star
            int col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            //mirror
            if(row < n){
                star++;
            }
            else{
                star--;
            }
            //next line in prep
            System.out.println();
            row++;
        }
    }
}
