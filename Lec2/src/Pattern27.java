public class Pattern27 {
    public static void main(String[] args) {
        // Vertical mirroring only on number patterns
        int row = 1;
        int n = 5;
        int star = 1;
        int space = n-1;
        while(row <= n){
            //space
            int col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            //star
            col = 1;
            int val = 1;
            while(col <= star){
                //mirror
                System.out.print(val + " ");
                if(col < (star/2)+1){
                    val++;
                }
                else{
                    val--;
                }
                col++;
            }
            //next line in prep
            System.out.println();
            row++;
            star+=2;
            space--;
        }
    }
}
