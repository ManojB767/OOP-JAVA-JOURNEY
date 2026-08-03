package OOPS_JAVA.Comparing;

public class Student implements Comparable<Student>{
int rollno;
String name;
public Student(int n, String nam){
    this.rollno=n;
    this.name=nam;
}
@Override
public String toString(){
    String str="";
    str +=  name;

    return str;
}

    @Override
    public int compareTo(Student o) {

        return 0;
    }
}
