package OOPS_JAVA.A;

public class StaticBlock {
    static int a =5;
    static int b = a*5;
    static String c= ""+a+b;
    static {
        System.out.println(c + " thi wiuhfkwrhfukerfoubwvk. ");

    }

    public static void main(String[] args) {
        StaticBlock manoj = new StaticBlock();
        System.out.println(manoj.c);
    }
}
