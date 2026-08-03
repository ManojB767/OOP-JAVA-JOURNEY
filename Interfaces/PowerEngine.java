package OOPS_JAVA.Interfaces;

public class PowerEngine implements Engine{
    int n ;
    public PowerEngine(int n){
        this . n = n;
    }

    @Override
    public void start() {
        System.out.println("Power engine start with a HP of"+n);
    }

    @Override
    public void stop() {
        System.out.println("Power engine Stop");
    }

    @Override
    public void acc() {
        System.out.println("Power engine boost from 0 to" +n/2 +"KmPh");
    }
}
