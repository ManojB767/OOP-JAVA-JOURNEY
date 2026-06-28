package OOPS_JAVA.A;

public class Human {
    int rum;
    String name;
    int sal;
    boolean job;
    static long population =1234567;
    static int count =1;
    public Human(int rum, String name, int sal, boolean job) {
        this.rum = rum;
        this.name = name;
        this.sal = sal;
        this.job = job;
        Human.count += 1;
        Human.population += 1;


    }
}
