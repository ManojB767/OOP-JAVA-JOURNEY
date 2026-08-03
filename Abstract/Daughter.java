package OOPS_JAVA.Abstract;


public class Daughter extends Parent2 {

     public Daughter(int age,String name){
        super (age,name);
    }

    @Override
   void career(){
        System.out.println(" i am Daughter of abstract parent class and my age is "+ age);

    }
    @Override
    void myName(){
        System.out.println("My name is "+ name);

    }
}
