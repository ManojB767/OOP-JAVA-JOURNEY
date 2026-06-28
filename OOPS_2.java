package OOPS_JAVA;

import java.util.Scanner;

public class OOPS_2 {

    public static void main(String[] args) {
        Integer a=120;
        Integer b=340;
        swap(a , b);
        Swapper ex1 = new Swapper(10 , 20);
        swap(ex1.a, ex1.b);
        System.out.println(""+ex1.a + ex1.b);
        Swapper ex2 = new Swapper(20 , 30);
    }
    static void swap(Integer a , Integer b){
        Integer temp = a;
        a = b;
        b = temp;
    }


}
class Swapper{
    Integer a=10;
    Integer b=20;
    Swapper(Integer n, Integer m){
        this.a= n;
        this.b=m;
    }

}
