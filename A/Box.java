package OOPS_JAVA.A;

public class Box {
    int l;
    int b;
    int h;

    Box() {
        this.l = -1;
        this.b = -1;
        this.h = -1;
    }

    Box(int l, int b, int h) {
        this.l = l;

        this.b = b;
        this.h = h;

    }
}
class Boxweigh extends Box {

    double weight;
    Boxweigh(double w){
        this.weight=w;
    }
    Boxweigh(int l , int b , int h){
        super(l,b,h);
    }

    public Boxweigh(int l, int b, int h, double weight) {
        super(l, b, h);
        this.weight = weight;
    }
  public  void toStrring(){
        System.out.println(this.weight);
        System.out.println(this.l);
        System.out.println(this.b);
        System.out.println(this.h);
    }



}