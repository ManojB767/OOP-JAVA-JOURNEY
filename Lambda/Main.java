package OOPS_JAVA.Lambda;

public class Main {
    public static void main(String[] args) {

        int c,a, b;
        a = 5;
        b = 0;
        try{
            c= divide(a,b);
        } catch (Exception e){
            c=1;
            System.out.println(e.getMessage());
        }
        System.out.println(c);
//        System.out.println(divide(a, b));
    }

    static int divide(int a, int b) {  //throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("u are trying to divide by Zero , it is  invalid");

        }

    }
}