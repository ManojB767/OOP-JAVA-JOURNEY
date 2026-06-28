package OOPS_JAVA;

import java.util.Scanner;

public class OOPS_1 {

    public static void main(String[] args) {
        int i=5;
        Student manoj = new Student(26696 , "Manoj", 86.357f);
        manoj.changeName(" BO REDDY MANOJ REDDY,");
        manoj.introduce();
        Student one = new Student();
        Student two =one;
        one.name="aasdfghjkl";
        System.out.println(one.name);
        two.name="ljkghsrtcgj";
        System.out.println(one.name);
    }



}
class Student{
    static int count=1;
    Scanner sc = new Scanner(System.in);
    int  rno;
    String  name;
    float  marks ;
    void changeName(String newName){
        this.name = newName;
    }

     void introduce(){
        System.out.println(" Hello my name is"+ this.name + "\n My roll number is "+ rno + "\n" +" ");
         System.out.println(" And my marks are "+ marks);


    }
    Student(){
        this (0,"default",50.65f);
        this.rno= count++;
    };
    Student(int rno){
        this.rno= count++;
        this.name= sc.next();
        this.marks=sc.nextFloat();
    }

    Student(int roll , String name , float marks){
        this.rno = roll;
        this. name = name;
        this.marks= marks;

    }
}