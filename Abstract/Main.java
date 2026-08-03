package OOPS_JAVA.Abstract;

public class Main {
    public static void main(String[] args) {
        Daughter obj = new Daughter(20,"daut");
        System.out.println(obj.age);
        obj.career();
        obj.myName();
    }
}
