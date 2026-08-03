package OOPS_JAVA.Abstract;

 public abstract class Parent2 {
     int age;
     String name;
     public Parent2(int age) {
         this.age = age;
     }
     public Parent2(int age, String name ){
         this.age = age;
         this.name = name;
     }

     abstract void career();
    abstract void myName();



}
