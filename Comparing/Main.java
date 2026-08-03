package OOPS_JAVA.Comparing;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

    Student rahul = new Student(101, "rahul");
    Student ojy = new Student(105, "ojy");
    Student dy = new Student(104, "dy");
    Student manoj = new Student(102, "manoj");
    Student manojReddy = new Student(103, "manojReddy");
    Student reddy = manojReddy;
        Student [] list ={rahul, ojy, dy, manoj, manojReddy, reddy};
    Arrays.sort(list , new Comparator<Student>(){

        @Override
        public int compare(Student o1 , Student o2) {
            return -(o1.rollno - o2.rollno);
        }
    });
    int [][] arr = {{2,3},{4,5},{6,3},{9,34},{32,46}};
    Arrays.sort(arr, (a,b) -> {
        return a[1] - b[1];

        });
        System.out.println(Arrays.deepToString(arr));
//        System.out.println(Arrays.toString(list));




    }

}
