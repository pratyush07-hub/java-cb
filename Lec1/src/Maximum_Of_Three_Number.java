public class Maximum_Of_Three_Number {
    public static void main(String[] args) {
        int a = 19;
        int b = 17;
        int c = 13;
        if(a>=b && a>=c){
            System.out.println("a is greater");
        } else{
            if(b>=c && b>= a){
                System.out.println("b is greater");
            } else{
                System.out.println("c is greater");
            }
        }
    }
}
