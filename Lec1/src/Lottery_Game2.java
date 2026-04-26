public class Lottery_Game2 {
    public static void main(String[] args) {
        int m = 120;
        if (m>=50 && m<=129) {
            System.out.println("Bike");
            if(m<=112){
                System.out.println("Hero Bike");
            } else{
                System.out.println("KTM");
            }
        } else if (m>=450 && m<569) {
            System.out.println("Mac Book");
            if(m<=491){
                System.out.println("M1");
            } else{
                System.out.println("m3");
            }
        } else if (m>=250 && m<=380) {
            System.out.println("Cycle");
            if(m<=311){
                System.out.println("Hero");
            } else{
                System.out.println("Atlas");
            }
        } else if (m>=650 && m<=785) {
            System.out.println("Kurkure");
            if(m<=701){
                System.out.println("Chillie");
            } else{
                System.out.println("Green");
            }
        } else{
            System.out.println("HBD");
        }
    }
}
