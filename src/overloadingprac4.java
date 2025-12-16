class interest {
    public int interestCalc(int a, int b) {
        return a * b / 100;
    }

    public int interestCalc(int a, int b, int c) {
        return a * b * c / 10;

    }

}
public class overloadingprac4 {
    public static void main(String []args){
        interest obj=new interest();
        System.out.println("Interest:"+obj.interestCalc(40,50));
        System.out.println("Interest with time:"+obj.interestCalc(40,60,40));
    }
}
