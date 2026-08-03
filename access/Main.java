package OOPS_JAVA.access;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        A obj= new A(34, "manoj");
        int [] arr = new int[34];
        int i=5;
        Arrays.fill(arr,i=i+1);
        obj.setArr(arr);
        System.out.println(Arrays.toString(obj.getArr()));

    }
}
